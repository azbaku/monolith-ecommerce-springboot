package com.mirza.monolithapp.service.impl;

import com.mirza.monolithapp.dto.ApiResponse;
import com.mirza.monolithapp.dto.CategoryDto;
import com.mirza.monolithapp.entity.Category;
import com.mirza.monolithapp.repository.CategoryRepository;
import com.mirza.monolithapp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private  final CategoryRepository repo;

    @Override
    public CategoryDto create(CategoryDto dto){

        Category  category = new Category();
        category.setName(dto.getName());

        Category saved = repo.save(category);

        CategoryDto response = new CategoryDto();
        response.setId(saved.getId());
        response.setName(saved.getName());

        return  response;


    }

    @Override
    public List<CategoryDto> getAll() {
        return repo.findAll().stream().map(
                c ->{CategoryDto dto= new CategoryDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        return dto;
                })
                .toList();
    }
}
