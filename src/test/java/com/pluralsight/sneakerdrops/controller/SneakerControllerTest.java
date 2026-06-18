package com.pluralsight.sneakerdrops.controller;

import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@WebMvcTest(SneakerController.class)
class SneakerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SneakerService sneakerService;

    @Test
    void getAll_SneakersExist_ReturnsThemAsJson() throws Exception {
        // Arrange
        Sneaker jordan = new Sneaker("Jordan Rise", 200.00, 2025, new Brand("Jordan"));
        Sneaker nike = new Sneaker("Nike Jordan", 100.00, 2023, new Brand("Nike"));
        when(sneakerService.search(null, null, null, null, null, null)).thenReturn(List.of(jordan, nike));

        //Act + Assert
        mockMvc.perform(get("/api/sneakers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].model").value("Jordan Rise"))
                .andExpect(jsonPath("$[1].model").value("Nike Jordan"));
    }
}