package com.safehaven.admin_panel.service;

import com.safehaven.admin_panel.dto.CreateCoverRequest;
import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateCoverRequest;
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
public class CoverService {

    private final CoverRepository repository;

    @Autowired
    public CoverService(CoverRepository repository) {
        this.repository = repository;
    }

    public Optional<Cover> getSpecificCover(Long id) {
        return this.repository.findById(id);
    }

    public Cover createCover(Long insuranceProductId, CreateCoverRequest req) {
        Cover cover = new Cover();

        return this.repository.save(cover);
    }

    public Optional<Cover> updateCover(Long id, UpdateCoverRequest req) {
        return this.repository.findById(id).map(existingCover -> {

            if (req.getName() != null) {
                existingCover.setName(req.getName());
            }
            if (req.getCoverType() != null) {
                existingCover.setCoverType(req.getCoverType());
            }
            if (req.getCoverageLimit() != null) {
                existingCover.setCoverageLimit(req.getCoverageLimit());
            }
            if (req.getDescription() != null) {
                existingCover.setDescription(req.getDescription());
            }

            return this.repository.save(existingCover);
        });
    }

    public boolean deleteCover(Long id) {
        if (!this.repository.existsById(id)) {
            return false;
        }
        this.repository.deleteById(id);
        return true;
    }
}
