package com.javasito.javasito.review.domain;

import com.javasito.javasito.product.domain.entity.Product;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Review {

    private Long id;
    private String comment;
    private Integer score;

    private Product product;
}
