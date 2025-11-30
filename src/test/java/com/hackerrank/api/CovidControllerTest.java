package com.hackerrank.api;

import com.hackerrank.api.controller.CovidController;
import com.hackerrank.api.model.Covid;
import com.hackerrank.api.service.CovidService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class CovidControllerTest {

    @Mock
    private CovidService covidService;

    @InjectMocks
    private CovidController covidController;

    private Covid covid1;
    private Covid covid2;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        covid1 = new Covid(1L, "country1", 100, 10, 20);
        covid2 = new Covid(2L, "country2", 200, 20, 30);
    }

    @Test
    public void testGetAllCovid() {
        List<Covid> covidList = Arrays.asList(covid1, covid2);
        when(covidService.getAllCovid()).thenReturn(covidList);

        List<Covid> result = covidController.getAllCovid();

        assertEquals(2, result.size());
        verify(covidService, times(1)).getAllCovid();
    }

    @Test
    public void testGetCovidById() {
        when(covidService.getCovidById(1L)).thenReturn(covid1);

        Covid result = covidController.getCovidById(1L);

        assertNotNull(result);
        assertEquals("country1", result.getCountry());
        assertEquals(100, result.getActive());
        verify(covidService, times(1)).getCovidById(1L);
    }

    @Test
    public void testCreateCovid() {
        when(covidService.createNewCovid(covid1)).thenReturn(covid1);

        Covid result = covidController.createCovid(covid1);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(covidService, times(1)).createNewCovid(covid1);
    }

    @Test
    public void testGetTop5ByDeath() {
        List<Covid> topList = Arrays.asList(covid2, covid1);
        when(covidService.getTop5By("death")).thenReturn(topList);

        List<Covid> result = covidController.getTop5By("death");

        assertEquals(2, result.size());
        verify(covidService, times(1)).getTop5By("death");
    }

    @Test
    public void testGetTotalByActive() {
        when(covidService.getTotalBy("active")).thenReturn(300L);

        Long result = covidController.getTotalBy("active");

        assertEquals(300L, result);
        verify(covidService, times(1)).getTotalBy("active");
    }
}
