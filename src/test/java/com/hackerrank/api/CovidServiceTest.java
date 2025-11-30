package com.hackerrank.api;

import com.hackerrank.api.exception.BadRequestException;
import com.hackerrank.api.exception.ElementNotFoundException;
import com.hackerrank.api.exception.ElementWithSameIdAlreadyExistsException;
import com.hackerrank.api.model.Covid;
import com.hackerrank.api.repository.CovidRepository;
import com.hackerrank.api.service.CovidService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class CovidServiceTest {

    @Mock
    private CovidRepository covidRepository;

    @InjectMocks
    private CovidService covidService;

    private Covid covid1;
    private Covid covid2;
    private Covid covid3;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        covid1 = new Covid(1L, "country1", 100, 10, 20);
        covid2 = new Covid(2L, "country2", 200, 20, 30);
        covid3 = new Covid(3L, "country3", 150, 15, 25);
    }

    @Test
    public void testGetAllCovid() {
        List<Covid> covidList = Arrays.asList(covid1, covid2, covid3);
        when(covidRepository.findAll()).thenReturn(covidList);

        List<Covid> result = covidService.getAllCovid();

        assertEquals(3, result.size());
        verify(covidRepository, times(1)).findAll();
    }

    @Test
    public void testGetCovidByIdSuccess() {
        when(covidRepository.findById(1L)).thenReturn(Optional.of(covid1));

        Covid result = covidService.getCovidById(1L);

        assertNotNull(result);
        assertEquals("country1", result.getCountry());
        verify(covidRepository, times(1)).findById(1L);
    }

    @Test
    public void testGetCovidByIdNotFound() {
        when(covidRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ElementNotFoundException.class, () -> {
            covidService.getCovidById(999L);
        });

        verify(covidRepository, times(1)).findById(999L);
    }

    @Test
    public void testCreateNewCovidSuccess() {
        Covid newCovid = new Covid(null, "country4", 50, 5, 10);
        when(covidRepository.save(newCovid)).thenReturn(new Covid(4L, "country4", 50, 5, 10));

        Covid result = covidService.createNewCovid(newCovid);

        assertNotNull(result);
        assertEquals("country4", result.getCountry());
        verify(covidRepository, times(1)).save(newCovid);
    }

    @Test
    public void testCreateNewCovidWithExistingId() {
        when(covidRepository.existsById(1L)).thenReturn(true);

        assertThrows(ElementWithSameIdAlreadyExistsException.class, () -> {
            covidService.createNewCovid(covid1);
        });

        verify(covidRepository, times(1)).existsById(1L);
    }

    @Test
    public void testGetTop5ByDeath() {
        List<Covid> covidList = Arrays.asList(covid2, covid3, covid1);
        when(covidRepository.findTop5ByOrderByDeathDesc()).thenReturn(covidList);

        List<Covid> result = covidService.getTop5By("death");

        assertEquals(3, result.size());
        verify(covidRepository, times(1)).findTop5ByOrderByDeathDesc();
    }

    @Test
    public void testGetTop5ByActive() {
        List<Covid> covidList = Arrays.asList(covid2, covid3, covid1);
        when(covidRepository.findTop5ByOrderByActiveDesc()).thenReturn(covidList);

        List<Covid> result = covidService.getTop5By("active");

        assertEquals(3, result.size());
        verify(covidRepository, times(1)).findTop5ByOrderByActiveDesc();
    }

    @Test
    public void testGetTop5ByRecovered() {
        List<Covid> covidList = Arrays.asList(covid2, covid3, covid1);
        when(covidRepository.findTop5ByOrderByRecoveredDesc()).thenReturn(covidList);

        List<Covid> result = covidService.getTop5By("recovered");

        assertEquals(3, result.size());
        verify(covidRepository, times(1)).findTop5ByOrderByRecoveredDesc();
    }

    @Test
    public void testGetTop5ByInvalidField() {
        assertThrows(BadRequestException.class, () -> {
            covidService.getTop5By("invalid");
        });
    }

    @Test
    public void testGetTotalByDeath() {
        when(covidRepository.sumDeath()).thenReturn(45L);

        Long result = covidService.getTotalBy("death");

        assertEquals(45L, result);
        verify(covidRepository, times(1)).sumDeath();
    }

    @Test
    public void testGetTotalByActive() {
        when(covidRepository.sumActive()).thenReturn(450L);

        Long result = covidService.getTotalBy("active");

        assertEquals(450L, result);
        verify(covidRepository, times(1)).sumActive();
    }

    @Test
    public void testGetTotalByRecovered() {
        when(covidRepository.sumRecovered()).thenReturn(75L);

        Long result = covidService.getTotalBy("recovered");

        assertEquals(75L, result);
        verify(covidRepository, times(1)).sumRecovered();
    }

    @Test
    public void testGetTotalByInvalidField() {
        assertThrows(BadRequestException.class, () -> {
            covidService.getTotalBy("invalid");
        });
    }
}
