package com.safehaven.admin_panel.dto;

import com.safehaven.admin_panel.model.ProductType;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class UpdateCoverRequest {
    private String name;
    private String coverType;
    private String description;

    @Positive
    private BigDecimal coverageLimit;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCoverType() {
        return coverType;
    }

    public void setCoverType(String coverType) {
        this.coverType = coverType;
    }

    public BigDecimal getCoverageLimit() {
        return coverageLimit;
    }

    public void setCoverageLimit(BigDecimal coverageLimit) {
        this.coverageLimit = coverageLimit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
