package com.mirza.monolithapp.controller;


import com.mirza.monolithapp.dto.ApiResponse;
import com.mirza.monolithapp.dto.CategoryDto;
import com.mirza.monolithapp.entity.Category;
import com.mirza.monolithapp.repository.CategoryRepository;
import com.mirza.monolithapp.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryDto>> create(@Valid @RequestBody CategoryDto dto){

        CategoryDto saved = categoryService.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<CategoryDto>builder()
                        .success(true)
                        .message("Category created")
                        .data(saved)
                        .build()
        );
    }

    @GetMapping
   public ResponseEntity<ApiResponse<List<CategoryDto>>> getAll(){
       List<CategoryDto>list = categoryService.getAll();

       return ResponseEntity.ok(
               ApiResponse.<List<CategoryDto>>builder().
                       success(true)
                       .message("Categories fetched")
                       .data(list)
                       .build()
       );

   }


}
