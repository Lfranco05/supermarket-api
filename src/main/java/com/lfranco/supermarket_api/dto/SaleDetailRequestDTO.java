package com.lfranco.supermarket_api.dto;

import lombok.Data;

@Data
public class SaleDetailRequestDTO {
    private Long productId;
    private Integer quantity;
}
