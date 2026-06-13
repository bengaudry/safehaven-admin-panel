package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.dto.CreateCoverRequest;
import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateProductRequest;
import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.model.InsuranceProduct;
import com.safehaven.admin_panel.model.ProductType;
import com.safehaven.admin_panel.service.InsuranceProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InsuranceProductController.class)
@ExtendWith(MockitoExtension.class)
public class InsuranceProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private InsuranceProductService service;

    // [GET] /products

    @Test
    void getAllProducts_WhenNoProductExists_ShouldReturn200AndEmptyArray() throws Exception {
        when(service.getAllProducts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/products")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void getAllProducts_WhenMultipleProductsExist_ShouldReturn200AndProductsInArray() throws Exception {
        InsuranceProduct prod1 = new InsuranceProduct("Product 1", ProductType.TRAVEL, BigDecimal.TEN);
        InsuranceProduct prod2 = new InsuranceProduct("Product 2", ProductType.HOME, BigDecimal.valueOf(42));

        ArrayList<InsuranceProduct> prodList = new ArrayList<>();
        prodList.add(prod1);
        prodList.add(prod2);

        when(service.getAllProducts()).thenReturn(prodList);

        mockMvc.perform(get("/products")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(2)))

                .andExpect(jsonPath("$[0].name").value("Product 1"))
                .andExpect(jsonPath("$[0].type").value("TRAVEL"))
                .andExpect(jsonPath("$[0].basePremium").value(10))

                .andExpect(jsonPath("$[1].name").value("Product 2"))
                .andExpect(jsonPath("$[1].type").value("HOME"))
                .andExpect(jsonPath("$[1].basePremium").value(42));
    }


    // [POST] /products

    @Test
    void createProduct_WhenWellFormed_ShouldReturn200AndProduct() throws Exception {
        CreateProductRequest request = new CreateProductRequest();
        request.setName("Product 1");
        request.setDescription("Product 1 description");
        request.setType(ProductType.TRAVEL);
        request.setBasePremium(BigDecimal.TEN);

        InsuranceProduct fakeSavedProduct = new InsuranceProduct();
        fakeSavedProduct.setId(1L);
        fakeSavedProduct.setName("Product 1");
        fakeSavedProduct.setBasePremium(BigDecimal.TEN);

        when(service.createProduct(any(CreateProductRequest.class))).thenReturn(fakeSavedProduct);

        mockMvc.perform(post("/products")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Product 1"))
                .andExpect(jsonPath("$.basePremium").value(10));
    }

    @Test
    void createProduct_WithInvalidData_ShouldReturn400AndErrors() throws Exception {
        CreateProductRequest request = new CreateProductRequest();
        request.setName("");
        request.setBasePremium(BigDecimal.valueOf(-40));

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.basePremium").exists())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.type").exists());
    }

    // [GET] /products/{id}

    @Test
    void getProductById_WhenProductExists_ShouldReturn200AndJson() throws Exception {
        InsuranceProduct fakeProduct = new InsuranceProduct();
        fakeProduct.setId(1L);
        fakeProduct.setName("Travel Safe Plus");
        fakeProduct.setBasePremium(new BigDecimal("20.00"));

        when(service.getSpecificProduct(1L)).thenReturn(Optional.of(fakeProduct));

        mockMvc.perform(get("/products/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Travel Safe Plus"))
                .andExpect(jsonPath("$.basePremium").value(20.0));
    }

    @Test
    void getProductById_WhenProductDoesNotExist_ShouldReturn404() throws Exception {
        InsuranceProduct fakeProduct = new InsuranceProduct();
        fakeProduct.setId(1L);
        fakeProduct.setName("Travel Safe Plus");
        fakeProduct.setBasePremium(new BigDecimal("20.00"));

        when(service.getSpecificProduct(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/products/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }


    // [PATCH] /products/{id}

    @Test
    void patchProductById_WhenProductExists_WithValidData_ShouldReturn200AndJson() throws Exception {
        UpdateProductRequest request = new UpdateProductRequest();
        request.setDescription("Description of product 1");

        InsuranceProduct fakeProduct = new InsuranceProduct();
        fakeProduct.setId(1L);
        fakeProduct.setName("Travel Safe Plus");
        fakeProduct.setBasePremium(new BigDecimal("20.00"));
        fakeProduct.setType(ProductType.TRAVEL);
        fakeProduct.setDescription("Description of product 1");

        when(service.updateProduct(eq(1L), any(UpdateProductRequest.class))).thenReturn(Optional.of(fakeProduct));

        mockMvc.perform(patch("/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Travel Safe Plus"))
                .andExpect(jsonPath("$.description").value("Description of product 1"));
    }

    @Test
    void patchProductById_WhenProductDoesNotExist_WithValidData_ShouldReturn404() throws Exception {
        UpdateProductRequest request = new UpdateProductRequest();
        request.setName("Product 2");
        request.setBasePremium(BigDecimal.TEN);
        request.setType(ProductType.TRAVEL);

        when(service.updateProduct(eq(1L), any(UpdateProductRequest.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(patch("/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void patchProductById_WhenProductExists_WithInvalidData_ShouldReturn400AndErrors() throws Exception {
        UpdateProductRequest request = new UpdateProductRequest();
        request.setName("");
        request.setBasePremium(BigDecimal.ZERO);

        mockMvc.perform(patch("/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.basePremium").exists());
    }


    // [DELETE] /products/{id}

    @Test
    void deleteProductById_WhenProductExists_ShouldReturn204() throws Exception {
        when(service.deleteProduct(1L)).thenReturn(true);

        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProductById_WhenProductDoesNotExist_ShouldReturn404() throws Exception {
        when(service.deleteProduct(1L)).thenReturn(false);

        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNotFound());
    }


    // [GET] /products/{id}/covers

    @Test
    void getProductCovers_WhenProductExists_ShouldReturn200AndJson() throws Exception {
        Cover cover1 = new Cover();
        cover1.setId(100L);
        cover1.setName("Medical Emergency");

        Cover cover2 = new Cover();
        cover2.setId(101L);
        cover2.setName("Trip Cancellation");

        InsuranceProduct fakeProduct = new InsuranceProduct();
        fakeProduct.setId(1L);
        fakeProduct.setCovers(List.of(cover1, cover2));

        when(service.getSpecificProduct(eq(1L))).thenReturn(Optional.of(fakeProduct));

        mockMvc.perform(get("/products/1/covers")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(100))
                .andExpect(jsonPath("$[1].name").value("Trip Cancellation"));
    }

    @Test
    void getProductCovers_WhenProductDoesNotExist_ShouldReturn404() throws Exception {
        when(service.getSpecificProduct(eq(1L))).thenReturn(Optional.empty());

        mockMvc.perform(get("/products/1/covers")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }


    // [POST] /products/{id}/covers

    @Test
    void addCoverToProduct_WhenProductExists_WithValidData_ShouldReturn201AndJson() throws Exception {
        CreateCoverRequest request = new CreateCoverRequest();
        request.setName("Medical Emergency");
        request.setCoverType("MEDICAL");
        request.setCoverageLimit(new BigDecimal("5000"));

        Cover cover =  new Cover();
        cover.setId(100L);
        cover.setName("Medical Emergency");
        cover.setCoverType("MEDICAL");
        cover.setCoverageLimit(new BigDecimal("5000"));

        when(service.addCoverToProduct(eq(1L), any(CreateCoverRequest.class)))
                .thenReturn(Optional.of(cover));

        mockMvc.perform(post("/products/1/covers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100));
    }

    @Test
    void addCoverToProduct_WithInvalidData_ShouldReturn400AndErrors() throws Exception {
        CreateCoverRequest request = new CreateCoverRequest();
        request.setName("");
        request.setCoverType("MEDICAL");
        request.setCoverageLimit(new BigDecimal("-5000"));

        mockMvc.perform(post("/products/1/covers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.coverageLimit").exists());
    }

}
