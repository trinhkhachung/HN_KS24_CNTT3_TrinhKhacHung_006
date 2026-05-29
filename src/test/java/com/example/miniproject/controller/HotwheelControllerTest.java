package com.example.miniproject.controller;

import com.example.miniproject.entity.Condition;
import com.example.miniproject.entity.Hotwheel;
import com.example.miniproject.exception.HotwheelNotFoundException;
import com.example.miniproject.service.HotwheelService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HotwheelController.class)
public class HotwheelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HotwheelService hotwheelService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllHotwheels() throws Exception {

        Hotwheel hotwheel = new Hotwheel(
                1L,
                "Ferrari F40",
                "Collectors Edition",
                1987,
                Condition.CARDED_MINT,
                false
        );

        when(hotwheelService.getAllHotwheels())
                .thenReturn(List.of(hotwheel));

        mockMvc.perform(get("/api/hotwheels"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].model").value("Ferrari F40"));
    }

    @Test
    void getHotwheelById_found() throws Exception {

        Hotwheel hotwheel = new Hotwheel(
                1L,
                "Ferrari F40",
                "Collectors Edition",
                1987,
                Condition.CARDED_MINT,
                false
        );

        when(hotwheelService.getHotwheelById(1L))
                .thenReturn(hotwheel);

        mockMvc.perform(get("/api/hotwheels/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.model").value("Ferrari F40"));
    }

    @Test
    void getHotwheelById_notFound() throws Exception {

        when(hotwheelService.getHotwheelById(1L))
                .thenThrow(new HotwheelNotFoundException("Not found"));

        mockMvc.perform(get("/api/hotwheels/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createHotwheel() throws Exception {

        Hotwheel hotwheel = new Hotwheel(
                1L,
                "Ferrari F40",
                "Collectors Edition",
                1987,
                Condition.CARDED_MINT,
                false
        );

        when(hotwheelService.createHotwheel(hotwheel))
                .thenReturn(hotwheel);

        mockMvc.perform(post("/api/hotwheels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(hotwheel)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.model").value("Ferrari F40"));
    }
}

