package com.hackerrank.api;

import com.hackerrank.api.controller.CovidController;
import com.hackerrank.api.model.Covid;
import com.hackerrank.api.service.CovidService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CovidController.class)
public class CovidIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CovidService covidService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllCovidEndpoint() throws Exception {
        Covid covid1 = new Covid(1L, "country1", 100, 10, 20);
        Covid covid2 = new Covid(2L, "country2", 200, 20, 30);
        List<Covid> covidList = Arrays.asList(covid1, covid2);

        when(covidService.getAllCovid()).thenReturn(covidList);

        mockMvc.perform(get("/covid"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].country").value("country1"))
                .andExpect(jsonPath("$[1].country").value("country2"));
    }

    @Test
    public void testGetCovidByIdEndpoint() throws Exception {
        Covid covid = new Covid(1L, "country1", 100, 10, 20);

        when(covidService.getCovidById(1L)).thenReturn(covid);

        mockMvc.perform(get("/covid/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.country").value("country1"))
                .andExpect(jsonPath("$.active").value(100));
    }

    @Test
    public void testCreateCovidEndpoint() throws Exception {
        Covid covid = new Covid(1L, "country1", 100, 10, 20);

        when(covidService.createNewCovid(any(Covid.class))).thenReturn(covid);

        mockMvc.perform(post("/covid")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(covid)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.country").value("country1"));
    }

    @Test
    public void testGetTop5ByDeathEndpoint() throws Exception {
        Covid covid1 = new Covid(1L, "country1", 100, 20, 10);
        Covid covid2 = new Covid(2L, "country2", 200, 10, 30);
        List<Covid> topList = Arrays.asList(covid1, covid2);

        when(covidService.getTop5By("death")).thenReturn(topList);

        mockMvc.perform(get("/covid/top5?by=death"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].death").value(20));
    }

    @Test
    public void testGetTotalByActiveEndpoint() throws Exception {
        when(covidService.getTotalBy("active")).thenReturn(300L);

        mockMvc.perform(get("/covid/total?by=active"))
                .andExpect(status().isOk())
                .andExpect(content().string("300"));
    }
}
