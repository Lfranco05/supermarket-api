package com.lfranco.supermarket_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class SaleRequestDTO {
    private Long branchId;
    private List<SaleDetailRequestDTO> items;
}
