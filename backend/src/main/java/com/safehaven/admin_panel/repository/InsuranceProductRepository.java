package com.safehaven.admin_panel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.safehaven.admin_panel.model.InsuranceProduct;

public interface InsuranceProductRepository extends JpaRepository<InsuranceProduct, Long> {
}
