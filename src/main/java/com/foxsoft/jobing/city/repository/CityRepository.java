package com.foxsoft.jobing.city.repository;

import com.foxsoft.jobing.city.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}