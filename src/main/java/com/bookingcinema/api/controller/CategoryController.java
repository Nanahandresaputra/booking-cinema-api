package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestCategoryDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseCategoryDto;
import com.bookingcinema.api.repository.CategoryRepository;
import com.bookingcinema.api.services.CategoryService;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryService categoryService, CategoryRepository categoryRepository) {
        this.categoryService = categoryService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseCategoryDto>> getCategories(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {

        List<ResponseCategoryDto> categoriesData = categoryService.getCategories(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseCategoryDto>>builder().respCode(HttpStatus.OK.value()).data(categoriesData)
                .pageNo(pageNo)
                .pageSize(pageSize)
                .total(categoryRepository.count())
                .build();
    }

    @PostMapping
    public WebResponseDto<String> createCategory(@RequestBody @Validated(OnCreate.class) RequestCategoryDto request) {
        categoryService.createCategory(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> upateCategory(@PathVariable String id, @RequestBody RequestCategoryDto request) {
        categoryService.updateCategory(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

}
