package com.mirza.monolithapp.service;

import com.mirza.monolithapp.dto.CategoryDto;
import com.mirza.monolithapp.entity.Category;

import java.util.List;

public interface CategoryService {


CategoryDto create(CategoryDto dto);
    List<CategoryDto> getAll();

}
