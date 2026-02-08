package com.exception.pratice.repository;

import com.exception.pratice.entity.Country;
import com.exception.pratice.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CountryRepo extends JpaRepository<Country, Integer> {
    //List<Country> findallcountries(Integer countryId);
}
