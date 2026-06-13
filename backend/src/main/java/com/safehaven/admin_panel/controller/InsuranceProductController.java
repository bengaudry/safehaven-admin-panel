package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.dto.CreateCoverRequest;
import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateProductRequest;
import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.service.InsuranceProductService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class InsuranceProductController {

    private final InsuranceProductService service;

    public InsuranceProductController(InsuranceProductService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<InsuranceProduct>> getAllProducts() {
        return ResponseEntity.ok(this.service.getAllProducts());
    }

    @PostMapping()
    public ResponseEntity<InsuranceProduct> createProduct(@Valid @RequestBody CreateProductRequest request) {
        InsuranceProduct savedProduct = this.service.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceProduct> getSpecificProduct(@PathVariable Long id) {
        return this.service.getSpecificProduct(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<InsuranceProduct> updateProduct(@PathVariable Long id, @Valid @RequestBody UpdateProductRequest req) {
        return this.service.updateProduct(id, req)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (this.service.deleteProduct(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/covers")
    public ResponseEntity<List<Cover>> getProductCovers(@PathVariable Long id) {
        return this.service.getSpecificProduct(id)
                .map(product -> ResponseEntity.ok(product.getCovers()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/covers")
    public ResponseEntity<Cover> createCoverForProduct(@PathVariable Long id, @Valid @RequestBody CreateCoverRequest req) {
        return this.service.addCoverToProduct(id, req)
                .map(cover -> ResponseEntity.status(HttpStatus.CREATED).body(cover))
                .orElse(ResponseEntity.notFound().build());
    }

}
