package com.lfranco.supermarket_api.dto;

import lombok.Data;

@Data
public class ProductDTO {
    private Long productId;
    private String name;
    private String category;
    private Double price;
    private String barcode;
}