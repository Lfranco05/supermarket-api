package com.lfranco.supermarket_api.service;

import com.lfranco.supermarket_api.dto.BranchSalesReportDTO;
import com.lfranco.supermarket_api.dto.TopProductDTO;
import com.lfranco.supermarket_api.entity.Branch;
import com.lfranco.supermarket_api.entity.Sale;
import com.lfranco.supermarket_api.exception.ResourceNotFoundException;
import com.lfranco.supermarket_api.repository.BranchRepository;
import com.lfranco.supermarket_api.repository.SaleDetailRepository;
import com.lfranco.supermarket_api.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final SaleRepository saleRepo;
    private final SaleDetailRepository saleDetailRepo;
    private final BranchRepository branchRepo;

    public BranchSalesReportDTO branchSales(Long branchId, LocalDate start, LocalDate end) {

        Branch branch = branchRepo.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada"));

        LocalDateTime startDt = start.atStartOfDay();
        LocalDateTime endDt = end.atTime(23, 59, 59);

        List<Sale> sales = saleRepo.findByBranchAndDateRange(branchId, startDt, endDt);

        long count = sales.size();
        double totalAmount = sales.stream()
                .mapToDouble(Sale::getTotal)
                .sum();

        return new BranchSalesReportDTO(branchId, branch.getName(), count, totalAmount);
    }

    public List<TopProductDTO> topProducts(int limit) {
        return saleDetailRepo.findTopProducts(PageRequest.of(0, limit));
    }
}