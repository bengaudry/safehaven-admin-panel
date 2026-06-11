package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.dto.UpdateCoverRequest;
import com.safehaven.admin_panel.model.Cover;

import com.safehaven.admin_panel.service.CoverService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/covers")
public class CoverController {

    private final CoverService service;

    public CoverController(CoverService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cover> getSpecificCover(@PathVariable Long id) {
        return this.service.getSpecificCover(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Cover> updateCover(@PathVariable Long id, @Valid @RequestBody UpdateCoverRequest req) {
        return this.service.updateCover(id, req)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCover(@PathVariable Long id) {
        if (this.service.deleteCover(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
