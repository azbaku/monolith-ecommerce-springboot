package com.mirza.monolithapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductDto {
    private Long id;

    @NotBlank(message ="Name boş ola bilmez")
    private String name;

    @Positive(message ="Qiymet 0-dan boyuk olmalidir")
    private Double price;

    @NotNull(message = "Category secilmelidir")
    private Long categoryId;




}
