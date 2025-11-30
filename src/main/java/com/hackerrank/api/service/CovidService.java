package com.hackerrank.api.service;

import com.hackerrank.api.exception.BadRequestException;
import com.hackerrank.api.exception.ElementNotFoundException;
import com.hackerrank.api.exception.ElementWithSameIdAlreadyExistsException;
import com.hackerrank.api.model.Covid;
import com.hackerrank.api.repository.CovidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CovidService {

    private final CovidRepository covidRepository;

    @Autowired
    public CovidService(CovidRepository covidRepository) {
        this.covidRepository = covidRepository;
    }

    public List<Covid> getAllCovid() {
        return covidRepository.findAll();
    }

    public Covid getCovidById(Long id) {
        return covidRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Covid entry not found with id: " + id));
    }

    public Covid createNewCovid(Covid covid) {
        if (covid.getId() != null && covidRepository.existsById(covid.getId())) {
            throw new ElementWithSameIdAlreadyExistsException(
                    "Covid entry with id " + covid.getId() + " already exists");
        }
        return covidRepository.save(covid);
    }

    public List<Covid> getTop5By(String field) {
        if (field == null || field.isEmpty()) {
            throw new BadRequestException("Field parameter cannot be null or empty");
        }

        List<Covid> allResults;
        switch (field.toLowerCase()) {
            case "death":
                allResults = covidRepository.findTop5ByOrderByDeathDesc();
                break;
            case "active":
                allResults = covidRepository.findTop5ByOrderByActiveDesc();
                break;
            case "recovered":
                allResults = covidRepository.findTop5ByOrderByRecoveredDesc();
                break;
            default:
                throw new BadRequestException("Invalid field: " + field);
        }

        return allResults.stream().limit(5).collect(Collectors.toList());
    }

    public Long getTotalBy(String field) {
        if (field == null || field.isEmpty()) {
            throw new BadRequestException("Field parameter cannot be null or empty");
        }

        switch (field.toLowerCase()) {
            case "death":
                return covidRepository.sumDeath();
            case "active":
                return covidRepository.sumActive();
            case "recovered":
                return covidRepository.sumRecovered();
            default:
                throw new BadRequestException("Invalid field: " + field);
        }
    }
}
