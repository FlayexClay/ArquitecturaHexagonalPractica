package com.javasito.javasito.product.application.command.update;

import com.javasito.javasito.common.application.mediator.Request;
import com.javasito.javasito.review.domain.Review;
import lombok.Data;

@Data
public class UpdateProductRequest implements Request<Void> {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String provider;
    private Review review;
    private Long categoryId;
}
