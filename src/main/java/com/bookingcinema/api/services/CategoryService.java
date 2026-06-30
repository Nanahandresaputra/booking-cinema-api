package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestCategoryDto;
import com.bookingcinema.api.dto.response.ResponseCategoryDto;
import com.bookingcinema.api.entity.CategoriesEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<ResponseCategoryDto> getCategories(Pageable pageable) {
        Page<CategoriesEntity> categories = categoryRepository.findAll(pageable);

        List<ResponseCategoryDto> categoriesData = categories.stream().map(category -> ResponseCategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .isActive(category.getIsActive())
                .build()).collect(Collectors.toList());

        return categoriesData;
    }

    @Transactional
    public String createCategory(RequestCategoryDto request) {
        CategoriesEntity category = new CategoriesEntity();

        category.setName(request.getName());

        category.setIsActive(request.getIsActive());

        categoryRepository.save(category);

        return "Success";
    }

    @Transactional
    public String updateCategory(String id, RequestCategoryDto request) {
        CategoriesEntity category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException());

        if(request.getName() != null){
            category.setName(request.getName());
        }

        if(request.getIsActive() != null){
             category.setIsActive(request.getIsActive());
        }

       

        categoryRepository.save(category);

        return "Success";
    }

}
