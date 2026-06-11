package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.service.InsuranceProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceProduct> getSpecificProduct(@PathVariable Long id) {
        return this.service.getSpecificProduct(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/covers")
    public ResponseEntity<List<Cover>> getProductCovers(@PathVariable Long id) {
        return this.service.getSpecificProduct(id)
                .map(product -> ResponseEntity.ok(product.getCovers()))
                .orElse(ResponseEntity.notFound().build());
    }

}
