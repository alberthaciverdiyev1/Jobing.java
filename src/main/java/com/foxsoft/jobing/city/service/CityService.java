package com.foxsoft.jobing.city.service;

import com.foxsoft.jobing.city.dto.CityRequest;
import com.foxsoft.jobing.city.dto.CityResponse;

import java.util.List;

public interface CityService {

    CityResponse create(CityRequest request);

    CityResponse update(Long Id, CityRequest request);

    List<CityResponse> getAll(String lang);

    CityResponse getById(Long id, String lang);

    void delete(Long id);
}
