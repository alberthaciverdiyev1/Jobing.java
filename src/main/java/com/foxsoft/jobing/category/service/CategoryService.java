package com.foxsoft.jobing.category.service;

import com.foxsoft.jobing.category.dto.CategoryRequest;
import com.foxsoft.jobing.category.dto.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(CategoryRequest request, MultipartFile image);

    CategoryResponse update(Long id, CategoryRequest request, MultipartFile image);

    List<CategoryResponse> getAll(String lang);

    CategoryResponse getById(Long id, String lang);

    void delete(Long id);
}
