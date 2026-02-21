package com.javasito.javasito.product.infraestructure.api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class UpdateProductDto {

    private Long id;
    @NotBlank
    private String name;
    @Length(min = 10, max = 255, message = "La descripcion minimo 10 y maximo 255")
    private String description;
    @DecimalMin(value = "0.01", inclusive = false)
    @DecimalMax(value = "999.99", inclusive = false)
    private Double price;
    private String provider;
    private ReviewDto review;
    private Long CategoryId;
}
