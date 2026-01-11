package com.mirza.monolithapp.service;

import com.mirza.monolithapp.dto.ProductDto;
import org.springframework.data.domain.Page;


import java.util.List;

public interface ProductService {

    ProductDto create(ProductDto dto);

    ProductDto getById(Long id);



    Page<ProductDto> getAll(int page, int size, String sortBy, String direction);


    ProductDto update(Long id, ProductDto dto);

    void delete(Long id);
}
