package com.exception.pratice.repository;

import com.exception.pratice.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {
    List<City> findByState_Id(Integer stateId);
}

