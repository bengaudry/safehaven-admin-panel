package com.safehaven.admin_panel.model;

import java.util.List;
import java.util.ArrayList;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;


@Entity
@Table(name = "insurance_products")
public class InsuranceProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductType type;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull
    @Positive
    @Column(name = "base_premium", nullable = false)
    private BigDecimal basePremium;

    @Column(nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "creation_datetime", nullable = false, updatable = false)
    private LocalDateTime creationDatetime;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cover> covers = new ArrayList<>();

    public InsuranceProduct() {
    }

    public InsuranceProduct(String name, ProductType type, BigDecimal basePremium) {
        this.name = name;
        this.type = type;
        this.basePremium = basePremium;
    }

    public InsuranceProduct(String name, ProductType type, BigDecimal basePremium, Boolean active) {
        this(name , type, basePremium);
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getBasePremium() {
        return basePremium;
    }

    public void setBasePremium(BigDecimal basePremium) {
        this.basePremium = basePremium;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreationDatetime() {
        return creationDatetime;
    }

    public void setCreationDatetime(LocalDateTime creationDatetime) {
        this.creationDatetime = creationDatetime;
    }

    public List<Cover> getCovers() {
        return covers;
    }

    public void setCovers(List<Cover> covers) {
        this.covers = covers;
    }

    public void addCover(Cover cover) {
        covers.add(cover);
        cover.setProduct(this);
    }

    public void removeCover(Cover cover) {
        covers.remove(cover);
        cover.setProduct(null);
    }
}
