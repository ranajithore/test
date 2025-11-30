package com.hackerrank.api.controller;

import com.hackerrank.api.model.Covid;
import com.hackerrank.api.service.CovidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/covid")
public class CovidController {

    private final CovidService covidService;

    @Autowired
    public CovidController(CovidService covidService) {
        this.covidService = covidService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Covid> getAllCovid() {
        return covidService.getAllCovid();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Covid getCovidById(@PathVariable Long id) {
        return covidService.getCovidById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Covid createCovid(@RequestBody Covid covid) {
        return covidService.createNewCovid(covid);
    }

    @GetMapping("/top5")
    @ResponseStatus(HttpStatus.OK)
    public List<Covid> getTop5By(@RequestParam("by") String by) {
        return covidService.getTop5By(by);
    }

    @GetMapping("/total")
    @ResponseStatus(HttpStatus.OK)
    public Long getTotalBy(@RequestParam("by") String by) {
        return covidService.getTotalBy(by);
    }
}
