package com.foxsoft.jobing.city.controller;

import com.foxsoft.jobing.city.dto.CityRequest;
import com.foxsoft.jobing.city.dto.CityResponse;
import com.foxsoft.jobing.city.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@Tag(name = "City", description = "City management APIs")

public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @Operation(summary = "Create a city", description = "Creates a city with 3 language support")
    @PostMapping
    public CityResponse create(@Valid @RequestBody CityRequest request) {
        return cityService.create(request);
    }

    @Operation(summary = "Get all cities", description = "Returns list of all cities with language selection")
    @GetMapping
    public List<CityResponse> getAll(@RequestHeader(value = "Accept-Language", defaultValue = "az") String lang ) {
        return cityService.getAll(lang);
    }

    @Operation(summary = "Get city by ID", description = "Returns a single city by its ID and language")
    @GetMapping("/{id}")
    public CityResponse getById( @PathVariable Long id, @RequestHeader(value = "Accept-Language", defaultValue = "tr") String lang) {
        return cityService.getById(id, lang);
    }

    @Operation(summary = "Delete city", description = "Deletes a city by its ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cityService.delete(id);
    }
}
