package com.javasito.javasito.product.infraestructure.api.dto;

import lombok.Data;

@Data
public class ReviewDto {

    private Long id;
    private String comment;
    private Integer score;
}
