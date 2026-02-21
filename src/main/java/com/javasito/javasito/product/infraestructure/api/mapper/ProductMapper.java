package com.javasito.javasito.product.infraestructure.api.mapper;

import com.javasito.javasito.category.domain.Category;
import com.javasito.javasito.product.application.command.create.CreateProductRequest;
import com.javasito.javasito.product.application.command.update.UpdateProductRequest;
import com.javasito.javasito.product.domain.entity.Product;
import com.javasito.javasito.product.infraestructure.api.dto.CreateProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.ProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.ReviewDto;
import com.javasito.javasito.product.infraestructure.api.dto.UpdateProductDto;
import com.javasito.javasito.review.domain.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {


    CreateProductRequest mapToCreateProductRequest(CreateProductDto productDto);

    UpdateProductRequest mapToUpdateProductRequest(UpdateProductDto productDto);

    @Mapping(target = "provider", source = "productDetail.provider")
    ProductDto mapToProductDto(Product product);

    @Mapping(target = "product", ignore = true)
    Review mapToReview(ReviewDto reviewDto);

    default List<String> mapToCategoryNames(List<Category> categories) {
        return categories.stream().map(Category::getName).toList();
    }
}
