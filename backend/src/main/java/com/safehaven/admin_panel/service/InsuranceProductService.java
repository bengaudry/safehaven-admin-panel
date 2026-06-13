package com.safehaven.admin_panel.service;

import com.safehaven.admin_panel.dto.CreateCoverRequest;
import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateProductRequest;
import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.repository.CoverRepository;
import com.safehaven.admin_panel.repository.InsuranceProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InsuranceProductService {

    private final InsuranceProductRepository repository;
    private final CoverRepository coverRepository;

    @Autowired
    public InsuranceProductService(InsuranceProductRepository repository, CoverRepository coverRepository) {
        this.repository = repository;
        this.coverRepository = coverRepository;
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
        return repository.findById(id).map(product -> {
            repository.delete(product);
            return true;
        }).orElse(false);
    }

    public Optional<Cover> addCoverToProduct(Long productId, CreateCoverRequest req) {
        return this.repository.findById(productId).map(product -> {
            Cover cover = new Cover();
            cover.setName(req.getName());
            cover.setCoverType(req.getCoverType());
            cover.setCoverageLimit(req.getCoverageLimit());
            cover.setDescription(req.getDescription());

            cover.setProduct(product);
            product.getCovers().add(cover);

            return this.coverRepository.save(cover);
        });
    }
}
