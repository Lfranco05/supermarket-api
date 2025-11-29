package com.lfranco.supermarket_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BranchSalesReportDTO {
    private Long branchId;
    private String branchName;
    private Long totalSalesCount;
    private Double totalAmount;
}