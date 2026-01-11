package com.mirza.monolithapp.service.impl;

import com.mirza.monolithapp.dto.ProductDto;
import com.mirza.monolithapp.entity.Category;
import com.mirza.monolithapp.entity.Product;
import com.mirza.monolithapp.exception.ResourceNotFoundException;
import com.mirza.monolithapp.repository.CategoryRepository;
import com.mirza.monolithapp.repository.ProductRepository;
import com.mirza.monolithapp.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final CategoryRepository categoryRepo;


    public ProductServiceImpl(ProductRepository repo, CategoryRepository categoryRepo) {
        this.repo = repo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public ProductDto create(ProductDto dto) {
        Product product = mapToEntity(dto);
        Product saved = repo.save(product);
        return mapToDto(saved);
    }

    @Override
    public ProductDto getById(Long id) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return mapToDto(product);
    }

    @Override
    public Page <ProductDto> getAll(int page,int size,String sortBy,String direction){
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                :Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);
        return  repo.findAll(pageable)
                .map(this::mapToDto);
    }


    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());

        Product updated = repo.save(existing);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {

        Product product = repo.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Product not found"));


        repo.delete(product);
    }

    // ---- Helper mapping methods ----

    private Product mapToEntity(ProductDto dto) {
        Product product= new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(()->new ResourceNotFoundException("Category not found"));
        product.setCategory(category);


        return product;
    }

    private ProductDto mapToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
       if(product.getCategory()!=null){
           dto.setCategoryId(product.getCategory().getId());
       }
        return dto;
    }
}

