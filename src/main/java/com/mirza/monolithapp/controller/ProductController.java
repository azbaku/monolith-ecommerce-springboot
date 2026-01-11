package com.mirza.monolithapp.controller;

import com.mirza.monolithapp.dto.ApiResponse;
import com.mirza.monolithapp.dto.ProductDto;
import com.mirza.monolithapp.entity.Product;
import com.mirza.monolithapp.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private  final ProductService service;


    public ProductController(ProductService service) {
        this.service = service;
    }





    @PostMapping
    public ResponseEntity<ApiResponse<ProductDto>> create(@Valid @RequestBody ProductDto dto){
        ProductDto created = service.create(dto);

        ApiResponse <ProductDto> response = ApiResponse.<ProductDto>builder()
                .success(true)
                .message("Product Created successfuly")
                .data(created).build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
}

    @GetMapping("/{id}")
    public  ResponseEntity<ApiResponse<ProductDto>> getById(@PathVariable Long id){

        ProductDto dto= service.getById(id);

        ApiResponse<ProductDto> response = ApiResponse.<ProductDto>builder()
                .success(true)
                .message("Product fetched successfuly")
                .data(dto).build();

        return ResponseEntity.ok(response);
    }



    @GetMapping
        public  ResponseEntity<ApiResponse<Page<ProductDto>>> getAll(
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue="10") int size,
         @RequestParam(defaultValue="id") String sortBy,
         @RequestParam(defaultValue = "asc") String direction){

       Page<ProductDto> result = service.getAll(page,size,sortBy,direction);


        ApiResponse<Page<ProductDto>> response = ApiResponse.<Page<ProductDto>>builder()
                .success(true)
                .message("Product fetched successfuly")
                .data(result)
                .build();
        return ResponseEntity.ok(response);
 }























    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDto>> update(@PathVariable Long id, @Valid @RequestBody ProductDto dto){
        ProductDto updated = service.update(id,dto);


        ApiResponse<ProductDto> response = ApiResponse.<ProductDto>builder()
                .success(true)
                .message("Product successfuly updated")
                .data(updated)
                .build();

        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse<Void>> delete (@PathVariable Long id){
        service.delete(id);

        ApiResponse <Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Product successfuly deleted")
                .build();


        return ResponseEntity.ok(response);
    }
}
