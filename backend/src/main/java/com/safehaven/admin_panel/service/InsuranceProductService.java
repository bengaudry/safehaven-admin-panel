package com.safehaven.admin_panel.service;

import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateProductRequest;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.repository.InsuranceProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InsuranceProductService {

    private final InsuranceProductRepository repository;

    @Autowired
    public InsuranceProductService(InsuranceProductRepository repository) {
        this.repository = repository;
    }

    public List<InsuranceProduct> getAllProducts() {
        return this.repository.findAll();
    }

    public Optional<InsuranceProduct> getSpecificProduct(Long id) {
        return this.repository.findById(id);
    }

    public InsuranceProduct createProduct(CreateProductRequest req) {
        InsuranceProduct insuranceProduct = new InsuranceProduct();

        insuranceProduct.setName(req.getName());
        insuranceProduct.setType(req.getType());
        insuranceProduct.setDescription(req.getDescription());
        insuranceProduct.setBasePremium(req.getBasePremium());
        insuranceProduct.setActive(req.isActive());

        return this.repository.save(insuranceProduct);
    }

    public Optional<InsuranceProduct> updateProduct(Long id, UpdateProductRequest req) {
        return this.repository.findById(id).map(existingProduct -> {

            if (req.getName() != null) {
                existingProduct.setName(req.getName());
            }
            if (req.getType() != null) {
                existingProduct.setType(req.getType());
            }
            if (req.getDescription() != null) {
                existingProduct.setDescription(req.getDescription());
            }
            if (req.getBasePremium() != null) {
                existingProduct.setBasePremium(req.getBasePremium());
            }
            if (req.isActive() != null) {
                existingProduct.setActive(req.isActive());
            }

            return this.repository.save(existingProduct);
        });
    }

    public boolean deleteProduct(Long id) {
        if (!this.repository.existsById(id)) {
            return false;
        }
        this.repository.deleteById(id);
        return true;
    }
}
