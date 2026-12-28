package com.mapit.sup.controller;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.entity.DepartmentFeature;
import com.mapit.sup.service.DepartmentFeatureService;
import com.mapit.sup.trade.dto.ApiResponse;

@RestController
@RequestMapping("/api/nav")
public class NavController {

    private final DepartmentFeatureService departmentFeatureService;

    public NavController(DepartmentFeatureService departmentFeatureService) {
        this.departmentFeatureService = departmentFeatureService;
    }

    @GetMapping("/sidebar")
    public ResponseEntity<ApiResponse<Map<String, Object>>> sidebar(Authentication authentication) {
        if (authentication == null
                || !authentication.isAuthenticated()
                || "anonymousUser".equalsIgnoreCase(authentication.getName())) {
            return ResponseEntity.ok(ApiResponse.fail("No active session"));
        }

        String username = authentication.getName();
        List<DepartmentFeature> sidebar =
                departmentFeatureService.getSidebarByUsername(username);
        List<DepartmentFeature> options = departmentFeatureService.getOptions(username);
        List<DepartmentFeature> additionalOptions =
                departmentFeatureService.getAdditionalOptions(username);

        List<Map<String, Object>> menus = sidebar.stream()
                .filter(feature -> "MENU".equalsIgnoreCase(feature.getType()))
                .sorted(Comparator.comparingInt(DepartmentFeature::getOrderBy))
                .map(this::toDto)
                .collect(Collectors.toList());

        List<Map<String, Object>> submenus = sidebar.stream()
                .filter(feature -> "SUBMENU".equalsIgnoreCase(feature.getType()))
                .sorted(Comparator.comparingInt(DepartmentFeature::getOrderBy))
                .map(this::toDto)
                .collect(Collectors.toList());

        List<Map<String, Object>> optionDtos = options.stream()
                .sorted(Comparator.comparingInt(DepartmentFeature::getOrderBy))
                .map(this::toDto)
                .collect(Collectors.toList());

        List<Map<String, Object>> additionalOptionDtos = additionalOptions.stream()
                .sorted(Comparator.comparingInt(DepartmentFeature::getOrderBy))
                .map(this::toDto)
                .collect(Collectors.toList());

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("messageCode", "NAV_SUCCESS");
        payload.put("menus", menus);
        payload.put("submenus", submenus);
        payload.put("options", optionDtos);
        payload.put("additionalOptions", additionalOptionDtos);
        return ResponseEntity.ok(ApiResponse.ok("Sidebar fetched successfully", payload));
    }

    private Map<String, Object> toDto(DepartmentFeature feature) {
        Map<String, Object> dto = new LinkedHashMap<>();
        dto.put("id", feature.getId());
        dto.put("name", feature.getName());
        dto.put("url", feature.getActionUrl());
        dto.put("actionUrl", feature.getActionUrl());
        dto.put("icon", feature.getActionTag());
        dto.put("actionTag", feature.getActionTag());
        dto.put("type", feature.getType());
        dto.put("order", feature.getOrderBy());
        dto.put("orderBy", feature.getOrderBy());
        dto.put("parentId", feature.getParentId());
        return dto;
    }

}


/*
 * package com.mapit.sup.controller;
 * 
 * import java.util.*; import java.util.stream.Collectors; import
 * org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.security.core.Authentication; import
 * org.springframework.web.bind.annotation.*;
 * 
 * import com.mapit.sup.entity.DepartmentFeature; import
 * com.mapit.sup.service.DepartmentFeatureService;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/nav") public class NavController {
 * 
 * @Autowired private DepartmentFeatureService departmentFeatureService;
 * 
 * @GetMapping("/sidebar") public Map<String, Object> sidebar(Authentication
 * auth) { if (auth == null) { return fail("NOT_AUTHENTICATED",
 * "No active session"); } String username = auth.getName();
 * 
 * // Fetch role-wise features List<DepartmentFeature> sidebar =
 * departmentFeatureService.getSidebarByUsername(username);
 * List<DepartmentFeature> options =
 * departmentFeatureService.getOptions(username); List<DepartmentFeature>
 * addOptions = departmentFeatureService.getAdditionalOptions(username);
 * 
 * // Split MENU vs SUBMENU (type comes from your entity)
 * List<Map<String,Object>> menus = sidebar.stream() .filter(df ->
 * "MENU".equalsIgnoreCase(safeType(df)))
 * .sorted(Comparator.comparingInt(this::safeOrder)) .map(this::toDto)
 * .collect(Collectors.toList());
 * 
 * List<Map<String,Object>> submenus = sidebar.stream() .filter(df ->
 * "SUBMENU".equalsIgnoreCase(safeType(df)))
 * .sorted(Comparator.comparingInt(this::safeOrder)) .map(this::toDto)
 * .collect(Collectors.toList());
 * 
 * List<Map<String,Object>> opts = options.stream()
 * .sorted(Comparator.comparingInt(this::safeOrder)) .map(this::toDto)
 * .collect(Collectors.toList());
 * 
 * List<Map<String,Object>> addOpts = addOptions.stream()
 * .sorted(Comparator.comparingInt(this::safeOrder)) .map(this::toDto)
 * .collect(Collectors.toList());
 * 
 * Map<String,Object> payload = new LinkedHashMap<>();
 * payload.put("messageCode", "NAV_SUCCESS"); payload.put("status", "SUCCESS");
 * payload.put("menus", menus); payload.put("submenus", submenus);
 * payload.put("options", opts); payload.put("additionalOptions", addOpts);
 * 
 * return payload; }
 * 
 * // ---------- helpers ----------
 * 
 * private Map<String,Object> fail(String code, String message) {
 * Map<String,Object> m = new LinkedHashMap<>(); m.put("messageCode", code);
 * m.put("status", "FAIL"); m.put("message", message); return m; }
 * 
 * private String safeType(DepartmentFeature df) { try { return df.getType(); }
 * catch (Exception e) { return null; } }
 * 
 * private int safeOrder(DepartmentFeature df) { try { return df.getOrderBy(); }
 * catch (Exception e) { return Integer.MAX_VALUE; } }
 * 
 * // Minimal, robust DTO builder (works even if some getters don’t exist)
 * private Map<String,Object> toDto(DepartmentFeature df) { Map<String,Object> m
 * = new LinkedHashMap<>(); // id m.put("id", invoke(df, "getId")); //
 * name/title Object name = firstNonNull( invoke(df, "getFeatureName"),
 * invoke(df, "getName"), invoke(df, "getTitle") ); m.put("name", name); // url
 * m.put("url", safe(df, "getActionUrl")); // icon (optional) m.put("icon",
 * safe(df, "getIcon")); // type/order/parent m.put("type", safe(df,
 * "getType")); m.put("order", invoke(df, "getOrderBy")); m.put("parentId",
 * firstNonNull(invoke(df, "getParentId"), invoke(df, "getParent"))); return m;
 * }
 * 
 * private Object firstNonNull(Object... arr) { for (Object o : arr) if (o !=
 * null) return o; return null; } private Object invoke(Object target, String
 * method) { try { return target.getClass().getMethod(method).invoke(target); }
 * catch (Exception e) { return null; } } private String safe(Object target,
 * String method) { Object o = invoke(target, method); return (o == null ? null
 * : String.valueOf(o)); } }
 * */