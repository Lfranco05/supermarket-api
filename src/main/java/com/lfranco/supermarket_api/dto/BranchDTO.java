package com.lfranco.supermarket_api.dto;

import lombok.Data;

@Data
public class BranchDTO {
    private Long branchId;
    private String name;
    private String address;
    private String phone;
    private String branchCode;
}