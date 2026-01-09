package com.foxsoft.jobing.category.controller;

import com.foxsoft.jobing.category.dto.CategoryRequest;
import com.foxsoft.jobing.category.dto.CategoryResponse;
import com.foxsoft.jobing.category.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@Tag(name = "Category", description = "Category management APIs")

public class CategoryController {
    protected final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public CategoryResponse create(
            @Parameter(description = "Category Data", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
            @RequestPart("data") CategoryRequest request,

            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        return categoryService.create(request, image);
    }
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Update category with image", description = "Updates a category and uploads image")
    public CategoryResponse update(@PathVariable Long id, @RequestPart("data") CategoryRequest request, @RequestPart(value = "image", required = false) MultipartFile image) {
        return categoryService.update(id, request, image);
    }


    @Operation(summary = "Get all categories", description = "Returns list of all categories with language selection")
    @GetMapping
    public List<CategoryResponse> getAll(@RequestHeader(value = "Accept-Language", defaultValue = "az") String lang) {
        return categoryService.getAll(lang);
    }

    @Operation(summary = "Get category by ID", description = "Returns a single category by its ID and language")
    @GetMapping("/{id}")
    public CategoryResponse getById(@PathVariable Long id, @RequestHeader(value = "Accept-Language", defaultValue = "az") String lang) {
        return categoryService.getById(id, lang);
    }

    @Operation(summary = "Delete category", description = "Deletes a category by its ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }
}
