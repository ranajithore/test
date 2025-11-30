package com.hackerrank.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hackerrank.api.model.Covid;
import com.hackerrank.api.repository.CovidRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
@Sql(executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD, scripts = "classpath:data.sql")
class CovidControllerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CovidRepository covidRepository;

    @Test
    void testCreation() throws Exception {
        Covid expectedRecord = new Covid();
        expectedRecord.setCountry("Test Country");
        expectedRecord.setActive(10);
        expectedRecord.setDeath(1);
        expectedRecord.setRecovered(2);

        String responseBody = mockMvc.perform(post("/covid")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(expectedRecord)))
                .andDo(print())
                .andExpect(jsonPath("$.id", greaterThan(0)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Covid actualRecord = objectMapper.readValue(responseBody, Covid.class);

        Assertions.assertEquals(expectedRecord.getCountry(), actualRecord.getCountry());
        Assertions.assertTrue(covidRepository.findById(actualRecord.getId()).isPresent(),
                "Persisted record should be retrievable from repository");
    }

    @Test
    void testGetAllReturnsAllRecords() throws Exception {
        int expectedSize = (int) covidRepository.count();

        mockMvc.perform(get("/covid"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(expectedSize)));
    }

    @Test
    void testGetCovidById() throws Exception {
        Covid existing = covidRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Seed data should provide at least one record"));

        mockMvc.perform(get("/covid/" + existing.getId()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(existing.getId()))
                .andExpect(jsonPath("$.country").value(existing.getCountry()));
    }

    @Test
    void testGetTop5ByDeath() throws Exception {
        List<Covid> expectedRanking = covidRepository.findAll().stream()
                .sorted(Comparator.comparing(Covid::getDeath).reversed())
                .limit(5)
                .collect(Collectors.toList());

        mockMvc.perform(get("/covid/top5").param("by", "death"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(expectedRanking.size())))
                .andExpect(jsonPath("$[0].country").value(expectedRanking.get(0).getCountry()));
    }

    @Test
    void testGetTotalByActive() throws Exception {
        long expectedTotal = covidRepository.findAll().stream()
                .mapToLong(covid -> covid.getActive() == null ? 0 : covid.getActive())
                .sum();

        mockMvc.perform(get("/covid/total").param("by", "active"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(String.valueOf(expectedTotal)));
    }
}
