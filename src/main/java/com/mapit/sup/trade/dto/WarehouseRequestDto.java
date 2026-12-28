package com.mapit.sup.trade.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class

WarehouseRequestDto {

//    @NotNull(message = "Office Id is required")
//    private Long officeId;

    @NotBlank(message = "warehouse name is required")
    private String warehouseNameEnglish;

    @NotBlank(message = "warehouse name is required")
    private String warehouseNameHindi;
    
    private String address;

    @NotBlank(message = "pincode is required")
    @Size(min = 6, max = 6, message = "Pincode must be 6 digits")
    private String pincode;

    @NotBlank(message = "city is required")
    @Size(max = 100, message = "City must be at most 100 characters")
    private String city;

    private String contactPerson;

    @NotBlank(message = "phone no. is required")
    @Size(min = 10, max = 10, message = "Phone number must be 10 digits")
    private String contactMobile;

    private String createdBy;

}
