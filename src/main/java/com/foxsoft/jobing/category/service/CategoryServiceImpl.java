package com.foxsoft.jobing.category.service;

import com.foxsoft.jobing.category.dto.CategoryRequest;
import com.foxsoft.jobing.category.dto.CategoryResponse;
import com.foxsoft.jobing.category.entity.Category;
import com.foxsoft.jobing.category.repository.CategoryRepository;
import com.foxsoft.jobing.city.entity.City;
import com.foxsoft.jobing.utils.ImageUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@Service
public class CategoryServiceImpl implements CategoryService {
    protected final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponse create(CategoryRequest request, MultipartFile image) {

        String imageUrl = ImageUtil.saveImage(image, "categories");

        Category category = new Category(
                request.getNameAz(),
                request.getNameRu(),
                request.getNameEn(),
                request.getNameTr(),
                imageUrl
        );

        Category saved = categoryRepository.save(category);

        return new CategoryResponse(saved.getId(), saved.getNameAz());
    }

    @Override
    public CategoryResponse update(Long id, CategoryRequest request, MultipartFile image) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category Not Found" + id));

        String imageUrl = ImageUtil.saveImage(image, "categories");

        category.setNameAz(request.getNameAz());
        category.setNameTr(request.getNameTr());
        category.setNameRu(request.getNameRu());
        category.setNameEn(request.getNameEn());
        category.setImageUrl(imageUrl);

        Category update = categoryRepository.save(category);

        return new CategoryResponse(id, update.getNameAz());
    }

    @Override
    public List<CategoryResponse> getAll(String lang) {
        return categoryRepository.findAll().stream().map(category -> new CategoryResponse(category.getId(),
                resolveNameByLang(category, lang))).toList();
    }

    @Override
    public CategoryResponse getById(Long id, String lang) {

        Category category = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found" + id));

        return new CategoryResponse(id, resolveNameByLang(category, lang));

    }

    @Override
    public void delete(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found" + id));
        ImageUtil.deleteImage(category.getImageUrl());
        categoryRepository.delete(category);
    }

    private String resolveNameByLang(Category category, String lang) {
        if ("en".equalsIgnoreCase(lang)) {
            return category.getNameEn();
        }
        if ("ru".equalsIgnoreCase(lang)) {
            return category.getNameRu();
        }
        if ("tr".equalsIgnoreCase(lang)) {
            return category.getNameTr();
        }
        return category.getNameAz();
    }
}
