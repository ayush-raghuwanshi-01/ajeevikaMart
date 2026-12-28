package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.dto.ReceiptRequestDto;
import com.mapit.sup.trade.dto.ReceiptResponseDto;
import com.mapit.sup.trade.entity.FinancialYear;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.entity.Receipt;
import com.mapit.sup.trade.repository.FinancialYearRepository;
import com.mapit.sup.trade.repository.ProductSupplierMappingRepository;
import com.mapit.sup.trade.repository.ReceiptRepository;
import com.mapit.sup.trade.service.ReceiptService;
import com.mapit.sup.util.SUPUtil;



@Service
public class ReceiptServiceImpl implements ReceiptService {

    @Autowired
    private FinancialYearRepository financialYearRepository;

    @Autowired
    private ReceiptRepository receiptRepository;

    @Autowired
    private ProductSupplierMappingRepository productSupplierMappingRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public List<ReceiptResponseDto> addReceipt(ReceiptRequestDto receiptRequestDto) {

        try {

            Receipt receipt = new Receipt();

            Optional<ProductSupplierMapping> o = productSupplierMappingRepository.findById(receiptRequestDto.getProductMappingId());

            if (o.isEmpty()) {
                throw new RuntimeException(
                        "Invalid product mapping ID: "
                                + receiptRequestDto.getProductMappingId());
            }


            Long receiptNo = nextReceiptNo(); // from counter table

            receipt.setReceiptNo(receiptNo);
            receipt.setWarehouseId(receiptRequestDto.getWarehouseId());
            receipt.setProductMappingId(receiptRequestDto.getProductMappingId());
            receipt.setProductMasterId(receiptRequestDto.getProductMasterId());
            receipt.setCategoryId(receiptRequestDto.getCategoryId());
            receipt.setSubCategoryId(receiptRequestDto.getSubCategoryId());
            receipt.setSupplierId(receiptRequestDto.getSupplierId());
            receipt.setSupplierEntityType(receiptRequestDto.getSupplierEntityType());
            receipt.setUomId(receiptRequestDto.getUomId());
            receipt.setBatchNo(receiptRequestDto.getBatchNo());
            receipt.setHsnCode(receiptRequestDto.getHsnCode());

            Double receivedQty=receiptRequestDto.getReceivedQuantity()!=null? receiptRequestDto.getReceivedQuantity() :0d;
            receipt.setReceivedQuantity(receivedQty);


            ProductSupplierMapping psm = o.get();
            Double itemRate =psm.getPriceMRP() != null ? psm.getPriceMRP() : 0d;
            receipt.setMrp(itemRate);

            receipt.setMsp(psm.getPriceMSP() != null ? psm.getPriceMSP() : 0d);

            Double sgst = receiptRequestDto.getSgstPercent() != null ? receiptRequestDto.getSgstPercent() : 0d;
            Double cgst = receiptRequestDto.getCgstPercent() != null ? receiptRequestDto.getCgstPercent() : 0d;

//            receipt.setSgstPercent(sgst);
//            receipt.setCgstPercent(cgst);

            Double dummySgst=0d;
            Double dummyCgst=0d;

            receipt.setSgstPercent(dummySgst);
            receipt.setCgstPercent(dummyCgst);

            BigDecimal itemAmount = BigDecimal.valueOf(receivedQty)
                    .multiply(BigDecimal.valueOf(itemRate))
                    .setScale(2, RoundingMode.HALF_UP);

            receipt.setItemAmount(itemAmount.doubleValue());

            BigDecimal totalAmount = itemAmount.add(
                    itemAmount.multiply(
                            BigDecimal.valueOf(dummySgst + dummyCgst)
                    ).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
            );



            receipt.setTotalAmount(totalAmount.doubleValue());

            LocalDate td = LocalDate.now();
            Date currentDate = java.sql.Date.valueOf(td); // convert LocalDate to java.sql.Date

            FinancialYear currentFy = financialYearRepository.findByDate(currentDate);
            if (currentFy == null) {
                throw new RuntimeException("No financial year found for current date: " + td);
            }

            receipt.setFinancialYear(currentFy);

            //sale price
            receipt.setSalePrice(receiptRequestDto.getSalePrice());


            User user = SUPUtil.getUserDetail();

            receipt.setCreatedBy(user.getUsername());
            receipt.setModifiedBy(user.getUsername());
            receipt.setCreatedDate(LocalDateTime.now());
            receipt.setModifiedDate(new Date());

            //save record in DB
            receiptRepository.save(receipt);

            List<Object[]> rows = receiptRepository.getReceiptReportByReceiptNo(receiptNo);

            if (rows == null || rows.isEmpty()) {
                throw new RuntimeException(
                        "Receipt saved but fetch failed. ReceiptNo: "
                                + receiptNo);
            }


            return mapRowsToReceiptResponseDto(rows);

        }catch (Exception e) {

            // Important: rethrow to trigger rollback
            throw new RuntimeException(
                    "Receipt transaction failed", e);
        }

    }

    //Generate receiptNo from counters table
    private  Long nextReceiptNo(){

        Long receiptNo= jdbcTemplate.queryForObject(
                "SELECT next_val FROM receipt_counters WHERE name='RECEIPT' FOR UPDATE", Long.class
        );

        jdbcTemplate.update(
                "UPDATE receipt_counters SET next_val =next_val+1 WHERE name ='RECEIPT'"
        );

        return receiptNo;
    }

    @Override
    public List<ReceiptResponseDto> getAllReceiptReport(Long warehouseId ,Boolean isWarehouseUser) {

        List<Object[]> rows =
                receiptRepository.getLatestReceiptReport(warehouseId ,isWarehouseUser);

        return mapRowsToReceiptResponseDto(rows);
    }


    @Override
    public List<ReceiptResponseDto> getReceiptByReceiptNo(Long receiptNo) {

        List<Object[]> rows =
                receiptRepository.getReceiptReportByReceiptNo(receiptNo);

        if (rows.isEmpty()) {
            throw new RuntimeException(
                    "Receipt not found: " + receiptNo);
        }

        return mapRowsToReceiptResponseDto(rows);
    }

    @Override
    public List<ReceiptResponseDto> getReceiptByPsmId(Long psmId, Long warehouseId) {

        List<Object[]> rows =receiptRepository.getReceiptReportByPsmId(psmId ,warehouseId);

        return  mapRowsToReceiptResponseDto(rows);

    }


    //-----------------------------------------------------Helper Methods------------------------------------------------------------------------------------------


    private BigDecimal toBigDecimal(Object value) {
        if (value == null) return BigDecimal.ZERO;

        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }

        if (value instanceof Number) {
            return BigDecimal.valueOf(((Number) value).doubleValue());
        }

        throw new IllegalArgumentException(
                "Cannot convert to BigDecimal: " + value);
    }

    private Map<Long, List<String>> buildMemberMap(
            List<Long> productIds) {

        if (productIds.isEmpty()) {
            return Collections.emptyMap();
        }

        List<Object[]> rows =
                receiptRepository
                        .findMembersByProductIds(productIds);

        Map<Long, List<String>> map = new HashMap<>();

        for (Object[] row : rows) {

            Long productId =
                    ((Number) row[0]).longValue();

            String memberName =
                    (String) row[1];

            map.computeIfAbsent(productId,
                            k -> new ArrayList<>())
                    .add(memberName);
        }

        return map;
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }


    private ReceiptResponseDto mapRowToReceiptResponseDto( Object[] row,  Map<Long, List<String>> memberMap) {

        ReceiptResponseDto res =  new ReceiptResponseDto();

        res.setShgCode((String) row[0]);
        res.setShgName((String) row[1]);
        res.setShgBlock((String) row[2]);
        res.setShgDistrict((String) row[3]);
        res.setProductName((String) row[4]);
        res.setCategoryName((String) row[5]);
        res.setSubCategoryName((String) row[6]);
        res.setWarehouseName((String) row[7]);
        res.setUnit((String) row[8]);

        BigDecimal rate =
                toBigDecimal(row[9]);

        BigDecimal qty =
                toBigDecimal(row[10]);

        res.setItemRate(rate);
        res.setReceiveQuantity(qty);


        Long productId = row[11] != null
                ? ((Number) row[11]).longValue()
                : null;

        res.setShgMembersName( memberMap.getOrDefault(productId, Collections.emptyList())
        );

        BigDecimal sgst =toBigDecimal(row[12]);
        BigDecimal cgst =toBigDecimal(row[13]);

        res.setSgstPercent(sgst);
        res.setCgstPercent(cgst);


        res.setHsnCode((String)row[14]);

        Long receiptNo= row[15] != null ? ((Number) row[15]).longValue(): null;

        res.setReceiptNo(receiptNo);

        BigDecimal itemAmount =toBigDecimal(row[16]);
        res.setItemAmount(itemAmount);

        BigDecimal totalAmount = toBigDecimal(row[17]);
        res.setTotalAmount(totalAmount);

        res.setDateRecieved((LocalDateTime) row[18]);

        Long warehouseId = row[19] != null
                ? ((Number) row[19]).longValue()
                : null;

        res.setWarehouseId(warehouseId);

        Long psmId = row[20] != null
                ? ((Number) row[20]).longValue()
                : null;

        res.setProductMappingId(psmId);
        if (row.length > 21) {
            String gst = (String) row[21];
            res.setGstNo(gst);
        }
        if (row.length > 22) {
            res.setProductNameHindi((String) row[22]);
        }
        if (row.length > 23) {
            res.setCategoryNameHindi((String) row[23]);
        }
        if (row.length > 24) {
            res.setSubCategoryNameHindi((String) row[24]);
        }
        if (row.length > 25) {
            res.setWarehouseNameHindi((String) row[25]);
        }

        return res;
    }


    private List<ReceiptResponseDto> mapRowsToReceiptResponseDto(  List<Object[]> rows) {

        // Step 1: collect all product IDs
        List<Long> productIds = rows.stream()
                .map(row -> row[11] != null
                        ? ((Number) row[11]).longValue()
                        : null)
                .filter(Objects::nonNull)
//                .distinct()
                .collect(Collectors.toList());

        // Step 2: fetch all members once
        Map<Long, List<String>> memberMap = buildMemberMap(productIds);

        // Step 3: map DTOs
        List<ReceiptResponseDto> list =
                new ArrayList<>();

        for (Object[] row : rows) {

            ReceiptResponseDto dto = mapRowToReceiptResponseDto( row, memberMap);

            list.add(dto);
        }

        return list;
    }



//    public byte[] generateReceiptPdf(Long receiptNo) {
//
//        List<ReceiptResponseDto> data = getReceiptByReceiptNo(receiptNo);
//
//        if (data.isEmpty()) {
//            throw new RuntimeException("Receipt not found");
//        }
//
//        try {
//
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//
//            Document document = new Document();
//            PdfWriter.getInstance(document, out);
//
//            document.open();
//
//            // Title
//            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
//            Paragraph title = new Paragraph("Receipt", titleFont);
//            title.setAlignment(Element.ALIGN_CENTER);
//            document.add(title);
//
//            document.add(new Paragraph("Receipt No: " + receiptNo));
//            document.add(new Paragraph(" "));
//
//            // Table
//            PdfPTable table = new PdfPTable(6);
//            table.setWidthPercentage(100);
//
//            table.addCell("Product");
//            table.addCell("Category");
//            table.addCell("Qty");
//            table.addCell("Rate");
//            table.addCell("Amount");
//            table.addCell("HSN");
//
//            for (ReceiptResponseDto r : data) {
//
//                table.addCell(safe(r.getProductName()));
//                table.addCell(safe(r.getCategoryName()));
//                table.addCell(String.valueOf(r.getReceiveQuantity()));
//                table.addCell(String.valueOf(r.getItemRate()));
//                table.addCell(String.valueOf(r.getItemAmount()));
//                table.addCell(safe(r.getHsnCode()));
//            }
//
//            document.add(table);
//
//            document.close();
//
//            return out.toByteArray();
//
//        } catch (Exception e) {
//            throw new RuntimeException("PDF generation failed", e);
//        }
//    }



}
