package com.lfranco.supermarket_api.repository;

import com.lfranco.supermarket_api.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    boolean existsByBranchCode(String branchCode);
}
