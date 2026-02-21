package com.javasito.javasito.product.domain.entity;

import com.javasito.javasito.category.domain.Category;
import com.javasito.javasito.productDetail.domain.ProductDetail;
import com.javasito.javasito.review.domain.Review;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class Product {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String image;

    private ProductDetail productDetail;
    private List<Review> reviews;
    private List<Category> categories;

}
