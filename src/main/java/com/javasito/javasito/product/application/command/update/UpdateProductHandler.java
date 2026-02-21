package com.javasito.javasito.product.application.command.update;

import com.javasito.javasito.category.domain.Category;
import com.javasito.javasito.category.infraestructure.CategoryEntityMapper;
import com.javasito.javasito.category.infraestructure.QueryCategoryRepository;
import com.javasito.javasito.common.application.mediator.RequestHandler;
import com.javasito.javasito.product.domain.entity.Product;
import com.javasito.javasito.product.domain.exception.ProductNotFoundException;
import com.javasito.javasito.product.domain.port.ProductRepository;
import com.javasito.javasito.productDetail.domain.ProductDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UpdateProductHandler implements RequestHandler<UpdateProductRequest, Void> {

    private final ProductRepository productRepository;
    private final QueryCategoryRepository queryCategoryRepository;
    private final CategoryEntityMapper categoryEntityMapper;

    @Override
    public Void handle(UpdateProductRequest request) {

        log.info("Updating product with ID {}", request.getId());

        Product product = productRepository.findById(request.getId()).orElseThrow(() -> new ProductNotFoundException(request.getId()));

        ProductDetail productDetail = product.getProductDetail();

        productDetail.setProvider(request.getProvider());

        product.getReviews().add(request.getReview());

        Category category = queryCategoryRepository.findById(request.getCategoryId())
                .map(categoryEntityMapper::mapToCategory)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.getCategories().add(category);

        productRepository.upsert(product);

        log.info("Updated product with ID {}", request.getId());

        return null;
    }

    @Override
    public Class<UpdateProductRequest> getRequestType() {
        return UpdateProductRequest.class;
    }
}
