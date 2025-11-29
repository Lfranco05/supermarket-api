package com.lfranco.supermarket_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class SaleResponseDTO {

    private Long saleId;
    private LocalDateTime datetime;
    private Long branchId;
    private Double total;
    private List<SaleItemDTO> items;

    @Data
    @AllArgsConstructor
    public static class SaleItemDTO {
        private Long productId;
        private String productName;
        private Integer quantity;
        private Double unitPrice;
        private Double subtotal;
    }
}