package com.example.springcrud2.dto;

import com.example.springcrud2.model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private Long idDto;
    private String name;
    private double price;
    private String description;

    private CategoryDto categoryDto;

    private List<CountryDto> countryDto;
}
