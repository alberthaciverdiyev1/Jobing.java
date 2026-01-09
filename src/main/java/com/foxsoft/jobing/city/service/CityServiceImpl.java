package com.foxsoft.jobing.city.service;

import com.foxsoft.jobing.city.dto.CityRequest;
import com.foxsoft.jobing.city.dto.CityResponse;
import com.foxsoft.jobing.city.entity.City;
import com.foxsoft.jobing.city.repository.CityRepository;
import com.foxsoft.jobing.city.validation.CityCreateValidator;
import com.foxsoft.jobing.city.validation.CityUpdateValidator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;
    private final CityCreateValidator createValidator;
    private final CityUpdateValidator updateValidator;

    public CityServiceImpl(CityRepository cityRepository, CityCreateValidator createValidator, CityUpdateValidator updateValidator) {
        this.cityRepository = cityRepository;
        this.createValidator = createValidator;
        this.updateValidator = updateValidator;
    }
    @Override
    public CityResponse create(CityRequest request) {
        createValidator.validate(request);

        City city = new City(
                request.getNameAz(),
                request.getNameTr(),
                request.getNameEn(),
                request.getNameRu()
        );

        City saved = cityRepository.save(city);

        return new CityResponse(saved.getId(), saved.getNameAz());
    }

    @Override
    public CityResponse update(Long id, CityRequest request) {
        updateValidator.validate(request);

        City city = cityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("City not found with id: " + id));

        city.setNameTr(request.getNameTr());
        city.setNameEn(request.getNameEn());
        city.setNameRu(request.getNameRu());

        City updated = cityRepository.save(city);

        return new CityResponse(updated.getId(), updated.getNameAz());
    }

    @Override
    public List<CityResponse> getAll(String lang) {
        return cityRepository.findAll()
                .stream()
                .map(city -> new CityResponse(
                        city.getId(),
                        resolveNameByLang(city, lang)
                ))
                .toList();
    }

    @Override
    public CityResponse getById(Long id, String lang) {

        City city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));

        return new CityResponse(
                city.getId(),
                resolveNameByLang(city, lang)
        );
    }

    @Override
    public void delete(Long id) {
        cityRepository.deleteById(id);
    }

    private String resolveNameByLang(City city, String lang) {
        if ("en".equalsIgnoreCase(lang)) {
            return city.getNameEn();
        }
        if ("ru".equalsIgnoreCase(lang)) {
            return city.getNameRu();
        }
        if ("tr".equalsIgnoreCase(lang)) {
            return city.getNameTr();
        }
        return city.getNameAz();
    }
}
