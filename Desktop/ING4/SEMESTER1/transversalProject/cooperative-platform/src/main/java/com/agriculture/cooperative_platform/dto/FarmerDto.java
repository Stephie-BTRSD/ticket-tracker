package com.agriculture.cooperative_platform.dto;

import lombok.Data;

@Data
public class FarmerDto {
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String qrCode;
    private String location;
    private String language;
    private Long cooperativeId;
}
