package com.lfranco.supermarket_api.service;

import com.lfranco.supermarket_api.dto.SaleRequestDTO;
import com.lfranco.supermarket_api.dto.SaleResponseDTO;
import com.lfranco.supermarket_api.entity.*;
import com.lfranco.supermarket_api.exception.ResourceNotFoundException;
import com.lfranco.supermarket_api.repository.BranchRepository;
import com.lfranco.supermarket_api.repository.ProductRepository;
import com.lfranco.supermarket_api.repository.SaleDetailRepository;
import com.lfranco.supermarket_api.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepo;
    private final BranchRepository branchRepo;
    private final ProductRepository productRepo;
    private final SaleDetailRepository saleDetailRepo;

    public SaleResponseDTO createSale(SaleRequestDTO dto) {

        Branch branch = branchRepo.findById(dto.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no existe"));

        Sale sale = new Sale();
        sale.setDatetime(LocalDateTime.now());
        sale.setBranch(branch);

        List<SaleDetail> details = new ArrayList<>();
        double total = 0.0;

        for (var item : dto.getItems()) {
            Product product = productRepo.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no existe: " + item.getProductId()));

            double unitPrice = product.getPrice();
            double subtotal = unitPrice * item.getQuantity();
            total += subtotal;

            SaleDetail detail = new SaleDetail();
            SaleDetailId id = new SaleDetailId();
            detail.setId(id);
            detail.setSale(sale);
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setUnitPrice(unitPrice);
            detail.setSubtotal(subtotal);
            details.add(detail);
        }

        sale.setTotal(total);
        sale.setDetails(details);

        Sale saved = saleRepo.save(sale);
        saleDetailRepo.saveAll(details);

        List<SaleResponseDTO.SaleItemDTO> items = new ArrayList<>();
        for (SaleDetail d : details) {
            items.add(new SaleResponseDTO.SaleItemDTO(
                    d.getProduct().getProductId(),
                    d.getProduct().getName(),
                    d.getQuantity(),
                    d.getUnitPrice(),
                    d.getSubtotal()
            ));
        }

        return new SaleResponseDTO(
                saved.getSaleId(),
                saved.getDatetime(),
                saved.getBranch().getBranchId(),
                saved.getTotal(),
                items
        );
    }

    public List<Sale> findAll() {
        return saleRepo.findAll();
    }

    public Sale findById(Long id) {
        return saleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada"));
    }

    public List<Sale> findByBranch(Long branchId) {
        return saleRepo.findByBranch_BranchId(branchId);
    }
}