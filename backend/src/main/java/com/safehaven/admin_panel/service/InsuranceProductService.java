package com.safehaven.admin_panel.service;

import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.repository.InsuranceProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InsuranceProductService {

    private final InsuranceProductRepository insuranceProductRepository;

    @Autowired
    public InsuranceProductService(InsuranceProductRepository insuranceProductRepository) {
        this.insuranceProductRepository = insuranceProductRepository;
    }

    public List<InsuranceProduct> getAllProducts() {
        return this.insuranceProductRepository.findAll();
    }

    public Optional<InsuranceProduct> getSpecificProduct(Long id) {
        return this.insuranceProductRepository.findById(id);
    }

}
