package com.safehaven.admin_panel.controller;

import com.safehaven.admin_panel.dto.UpdateCoverRequest;
import com.safehaven.admin_panel.model.Cover;
import com.safehaven.admin_panel.service.CoverService;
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
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CoverController.class)
@ExtendWith(MockitoExtension.class)
public class CoverControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CoverService service;

    // [GET] /covers/{id}

    @Test
    void getCoverById_WhenCoverExists_ShouldReturn200AndJson() throws Exception {
        Cover cover = new Cover();
        cover.setId(1L);
        cover.setName("Cover 1");
        cover.setCoverType("Type 1");

        when(service.getSpecificCover(1L)).thenReturn(Optional.of(cover));

        mockMvc.perform(get("/covers/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void getCoverById_WhenCoverDoesNotExists_ShouldReturn404() throws Exception {
        when(service.getSpecificCover(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/covers/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }


    // [PATCH] /covers/{id}

    @Test
    void patchCoverById_WhenCoverExists_WithValidData_ShouldReturn200AndJson() throws Exception {
        UpdateCoverRequest request = new UpdateCoverRequest();
        request.setName("Updated Medical Emergency");

        Cover fakeUpdatedCover = new Cover();
        fakeUpdatedCover.setId(100L);
        fakeUpdatedCover.setName("Updated Medical Emergency");
        fakeUpdatedCover.setCoverType("MEDICAL");
        fakeUpdatedCover.setCoverageLimit(new BigDecimal("5000"));

        when(service.updateCover(eq(100L), any(UpdateCoverRequest.class)))
                .thenReturn(Optional.of(fakeUpdatedCover));

        mockMvc.perform(patch("/covers/100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.name").value("Updated Medical Emergency"));
    }

    @Test
    void patchCoverById_WhenCoverDoesNotExist_WithValidData_ShouldReturn404() throws Exception {
        UpdateCoverRequest request = new UpdateCoverRequest();
        request.setName("Updated Name");

        when(service.updateCover(eq(1L), any(UpdateCoverRequest.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(patch("/covers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void patchCoverById_WithInvalidData_ShouldReturn400AndErrors() throws Exception {
        UpdateCoverRequest request = new UpdateCoverRequest();
        request.setName("");
        request.setCoverageLimit(new BigDecimal("-5000"));

        mockMvc.perform(patch("/covers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.coverageLimit").exists());
    }

    // [DELETE] /covers/{id}

    @Test
    void deleteCover_WhenCoverExists_ShouldReturn204() throws Exception {
        when(service.deleteCover(eq(1L))).thenReturn(true);

        mockMvc.perform(delete("/covers/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteCover_WhenCoverDoesNotExist_ShouldReturn404() throws Exception {
        when(service.deleteCover(eq(1L))).thenReturn(false);

        mockMvc.perform(delete("/covers/1"))
                .andExpect(status().isNotFound());
    }
}
