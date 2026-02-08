package com.exception.pratice.controller;

import com.exception.pratice.entity.City;
import com.exception.pratice.entity.Country;
import com.exception.pratice.entity.State;
import com.exception.pratice.repository.CityRepository;
import com.exception.pratice.repository.CountryRepo;
import com.exception.pratice.repository.StateRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LocationController {

    private final StateRepository stateRepo;
    private final CityRepository cityRepo;
    private final CountryRepo countryRepo;

    public LocationController(StateRepository stateRepo, CityRepository cityRepo, CountryRepo countryRepo) {
        this.stateRepo = stateRepo;
        this.cityRepo = cityRepo;
        this.countryRepo=countryRepo;
    }
@GetMapping("/Countries")
public List<Country> getCountries(){
        return countryRepo.findAll();
}
    @GetMapping("/states/{countryId}")
    public List<State> getStates(@PathVariable Integer countryId) {
        return stateRepo.findByCountry_Id(countryId);
    }

    @GetMapping("/cities/{stateId}")
    public List<City> getCities(@PathVariable Integer stateId) {
        return cityRepo.findByState_Id(stateId);
    }
}

