package com.mapit.sup.trade.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.InventorySummaryReportDTO;
import com.mapit.sup.trade.dto.OrderSummaryReportDTO;
import com.mapit.sup.trade.dto.PageData;
import com.mapit.sup.trade.dto.PaymentCollectionDTO;
import com.mapit.sup.trade.dto.PaymentDisbursementReportDto;
import com.mapit.sup.trade.dto.ProductPublishedReportDTO;
import com.mapit.sup.trade.dto.ShgRegistrationReportDTO;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.InventorySummaryReportService;
import com.mapit.sup.trade.service.OrderSummaryReportService;
import com.mapit.sup.trade.service.PaymentCollectionService;
import com.mapit.sup.trade.service.PaymentDisbursementService;
import com.mapit.sup.trade.service.ProductPublishedReportService;
import com.mapit.sup.trade.service.ShgRegistrationReportService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/reports")
public class MisController {

    @Autowired
    private ShgRegistrationReportService shgRegistrationReportService;

    @Autowired
    private ProductPublishedReportService productPublishedReportService;

    @Autowired
    private InventorySummaryReportService inventorySummaryReportService;

    @Autowired
    private OrderSummaryReportService orderSummaryReportService;

    @Autowired
    private CommonService commonService;

    @Autowired
    private PaymentCollectionService paymentCollectionService;

    @Autowired
    private PaymentDisbursementService paymentDisbursementService;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public static final Logger logger = LoggerFactory.getLogger(MisController.class);

    /** Demography-only scope (SHG report — no warehouse column). */
    private String buildCompQuery(HttpServletRequest request) {
        return buildCompQuery(request, null);
    }

    /**
     * @param warehouseSqlColumn e.g. {@code inv.warehouse_id}, {@code oi.warehouse_id},
     *        {@code ordit.warehouse_id}, {@code somd.warehouse_id}; null = demography only
     */
    private String buildCompQuery(HttpServletRequest request, String warehouseSqlColumn) {

        User user = SUPUtil.getUserDetail();
        if (user == null) {
            return " AND 1=0 ";
        }

        ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
        if (userProfileBean == null || userProfileBean.getUser() == null
                || userProfileBean.getUser().getRole() == null
                || userProfileBean.getOffice() == null) {
            return " AND 1=0 ";
        }

        String role = userProfileBean.getUser().getRole().getRoleCode();
        boolean isWarehouse = role != null && role.contains(Constants.ROLE_WAREHOUSE);
        boolean isDept = role != null && role.contains(Constants.ROLE_DEPARTMENT);
        if (!isWarehouse && !isDept) {
            logger.warn("MIS denied for role={}", role);
            return " AND 1=0 ";
        }

        // Warehouse: prefer warehouse_id when a column is provided
        if (isWarehouse && warehouseSqlColumn != null && !warehouseSqlColumn.isBlank()) {
            try {
                Long officeId = userProfileBean.getOffice().getOfficeId();
                Long warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(officeId);
                if (warehouseId == null) {
                    logger.warn("MIS warehouse scope: no warehouse for officeId={}", officeId);
                    return " AND 1=0 ";
                }
                return " AND " + warehouseSqlColumn + " = " + warehouseId;
            } catch (Exception e) {
                logger.warn("MIS warehouse scope failed: {}", e.getMessage());
                return " AND 1=0 ";
            }
        }

        // Dept (and WH without warehouse column): demography path
        if (userProfileBean.getOffice().getDemography() == null) {
            return " AND 1=0 ";
        }

        DemographyBean parentDemography = CommonData.getInstance().demography
                .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

        if (parentDemography == null) {
            return " AND 1=0 ";
        }

        Long demoId = parentDemography.getDemoGraphyId();
        Long demoTypeId = parentDemography.getDemographyTypeBean().getDemograpgyTypeId();

        if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_STATE
                || demoTypeId == Constants.DEMOGRAPHY_TYPEID_DIVISION) {
            return "";
        }
        if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
            return " AND d_dist.demographyid = " + demoId;
        }
        if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
            return " AND d_blk.demographyid = " + demoId;
        }

        return " AND 1=0 ";
    }

    private boolean isWarehouseRole(HttpServletRequest request) {
        try {
            User user = SUPUtil.getUserDetail();
            if (user == null) {
                return false;
            }
            ProfileBean pb = commonService.getLoggedInUserDetails(user, request);
            String role = pb != null && pb.getUser() != null && pb.getUser().getRole() != null
                    ? pb.getUser().getRole().getRoleCode()
                    : null;
            return role != null && role.contains(Constants.ROLE_WAREHOUSE);
        } catch (Exception e) {
            return false;
        }
    }

    @GetMapping("/shg")
    public ResponseEntity<ApiResponse<PageData<ShgRegistrationReportDTO>>> getShgReport(HttpServletRequest request,
            @RequestParam(required = false) Integer fyId,
            @RequestParam(required = false) String shgName,
            @RequestParam(required = false) Integer districtId,
            @RequestParam(required = false) Integer blockId,
            @RequestParam(required = false) String status,
            Pageable pageable) {
        String compQuery = buildCompQuery(request, null);

        logger.info("MIS shg compQuery: {}", compQuery);
        try {
            Page<ShgRegistrationReportDTO> data = shgRegistrationReportService.getShgReport(fyId, shgName,
                    districtId, blockId, status, pageable, compQuery);
            return ResponseEntity.ok(ApiResponse.ok("SHG report fetched successfully", PageData.from(data)));
        } catch (Exception e) {
            logger.error("Error fetching SHG report", e);
            throw new RuntimeException("Error fetching SHG report", e);
        }
    }

    @GetMapping("/productPublished")
    public ResponseEntity<ApiResponse<PageData<ProductPublishedReportDTO>>> getProductPublishedReport(
            HttpServletRequest request,
            @RequestParam(required = false) String shgName,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String memberType,
            @RequestParam(required = false) Integer fyId,
            Pageable pageable) {
        String compQuery = buildCompQuery(request, "inv.warehouse_id");

        logger.info("MIS productPublished compQuery: {}", compQuery);

        Page<ProductPublishedReportDTO> data = productPublishedReportService.fetchProductPublishedReport(shgName,
                status, memberType, fyId, pageable, compQuery);
        return ResponseEntity.ok(ApiResponse.ok("Product published report fetched successfully", PageData.from(data)));
    }

    @GetMapping("/inventorySummary")
    public ResponseEntity<ApiResponse<PageData<InventorySummaryReportDTO>>> getInventorySummaryReport(
            HttpServletRequest request,
            @RequestParam(required = false) String shgName,
            @RequestParam(required = false) String warehouseFilter,
            @RequestParam(required = false) Integer warehouseId,
            @RequestParam(required = false) Integer fyId,
            Pageable pageable) {
        String compQuery = buildCompQuery(request, "inv.warehouse_id");

        // Warehouse callers must not override scope via client warehouseId
        Integer effectiveWarehouseId = isWarehouseRole(request) ? null : warehouseId;

        logger.info("MIS inventorySummary compQuery: {} clientWarehouseId={} effective={}", compQuery, warehouseId,
                effectiveWarehouseId);
        Page<InventorySummaryReportDTO> data = inventorySummaryReportService.getInventorySummaryReport(shgName,
                warehouseFilter, effectiveWarehouseId, fyId, pageable, compQuery);
        return ResponseEntity.ok(ApiResponse.ok("Inventory summary fetched successfully", PageData.from(data)));
    }

    @GetMapping("/orderSummary")
    public ResponseEntity<ApiResponse<PageData<OrderSummaryReportDTO>>> getOrderSummaryReport(
            HttpServletRequest request,
            @RequestParam(required = false) Integer orderStatus,
            @RequestParam(required = false) Integer orderId,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer fyId,
            Pageable pageable) {
        String compQuery = buildCompQuery(request, "ordit.warehouse_id");

        logger.info("MIS orderSummary compQuery: {}", compQuery);
        Page<OrderSummaryReportDTO> data = orderSummaryReportService.getOrderSummaryReport(orderStatus, orderId,
                search, fyId, pageable, compQuery);
        return ResponseEntity.ok(ApiResponse.ok("Order summary fetched successfully", PageData.from(data)));
    }

    @GetMapping("/paymentCollection")
    public ResponseEntity<ApiResponse<PageData<PaymentCollectionDTO>>> getPaymentCollectionReport(
            HttpServletRequest request,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String financialYear,
            Pageable pageable) {

        String compQuery = buildCompQuery(request, "oi.warehouse_id");

        logger.info("Payment Collection compQuery: {}", compQuery);

        Page<PaymentCollectionDTO> data = paymentCollectionService.getPaymentCollectionReport(search, financialYear,
                pageable, compQuery);
        return ResponseEntity.ok(ApiResponse.ok("Payment collection report fetched successfully", PageData.from(data)));
    }

    @GetMapping("/paymentDisbursement")
    public ResponseEntity<ApiResponse<PageData<PaymentDisbursementReportDto>>> getPaymentDisbursementReport(
            HttpServletRequest request,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long districtId,
            @RequestParam(required = false) Long blockId,
            @RequestParam(required = false) String financialYear,
            Pageable pageable) {

        String compQuery = buildCompQuery(request, "somd.warehouse_id");

        logger.info("Payment Disbursement compQuery: {}", compQuery);

        Page<PaymentDisbursementReportDto> data = paymentDisbursementService.getPaymentDisbursementReport(search,
                districtId, blockId, financialYear, pageable, compQuery);
        return ResponseEntity
                .ok(ApiResponse.ok("Payment disbursement report fetched successfully", PageData.from(data)));
    }
}
