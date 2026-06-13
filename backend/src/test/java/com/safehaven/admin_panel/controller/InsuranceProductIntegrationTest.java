package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.dto.CreateCoverRequest;
import com.safehaven.admin_panel.dto.CreateProductRequest;
import com.safehaven.admin_panel.dto.UpdateCoverRequest;
import com.safehaven.admin_panel.dto.UpdateProductRequest;
import com.safehaven.admin_panel.model.ProductType;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class InsuranceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void productAndCoverLifecycle_ShouldPersistInH2Database() throws Exception {

        // Create product
        CreateProductRequest productReq = new CreateProductRequest();
        productReq.setName("Global Travel Pro");
        productReq.setDescription("Comprehensive travel insurance");
        productReq.setType(ProductType.TRAVEL);
        productReq.setBasePremium(new BigDecimal("50.00"));

        MvcResult createProductResult = mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andReturn();

        String responseBody = createProductResult.getResponse().getContentAsString();
        long productId = objectMapper.readTree(responseBody).get("id").asLong();

        // Verify product exists in db
        mockMvc.perform(get("/products/" + productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Global Travel Pro"));

        // Add a cover to product
        CreateCoverRequest coverReq = new CreateCoverRequest();
        coverReq.setName("Baggage Loss");
        coverReq.setCoverType("LUGGAGE");
        coverReq.setCoverageLimit(new BigDecimal("1000.00"));

        MvcResult createCoverResult = mockMvc.perform(post("/products/" + productId + "/covers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(coverReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Baggage Loss"))
                .andReturn();

        responseBody = createCoverResult.getResponse().getContentAsString();
        long coverId = objectMapper.readTree(responseBody).get("id").asLong();

        // Verify if product has cover
        mockMvc.perform(get("/products/" + productId + "/covers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Baggage Loss"));

        // Update cover name
        UpdateCoverRequest updateCoverRequest =  new UpdateCoverRequest();
        updateCoverRequest.setName("Baggage Loss & Theft");
        mockMvc.perform(patch("/covers/" + coverId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateCoverRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Baggage Loss & Theft"));

        // Verify /covers/{id} endpoint :
        mockMvc.perform(get("/covers/" + coverId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Baggage Loss & Theft"));

        mockMvc.perform(delete("/covers/" + coverId))
                .andExpect(status().isNoContent());

        // Verify /covers/{id} endpoint returns 404
        mockMvc.perform(get("/covers/" + coverId))
                .andExpect(status().isNotFound());

        // Verify product has no cover
        mockMvc.perform(get("/products/" + productId + "/covers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        // Update product description
        UpdateProductRequest updateProductRequest = new UpdateProductRequest();
        updateProductRequest.setDescription("Comprehensive travel insurance for regular travelers");
        mockMvc.perform(patch("/products/" + productId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateProductRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Comprehensive travel insurance for regular travelers"));

        // Verify product has been updated in db
        mockMvc.perform(get("/products/" + productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Comprehensive travel insurance for regular travelers"));

        // Delete product
        mockMvc.perform(delete("/products/" + productId))
                .andExpect(status().isNoContent());

        // Check that by id endpoint returns 404 now
        mockMvc.perform(get("/products/" + productId))
                .andExpect(status().isNotFound());
    }
}
