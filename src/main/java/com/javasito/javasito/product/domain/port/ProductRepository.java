package com.javasito.javasito.product.domain.port;

import com.javasito.javasito.common.domain.PaginationQuery;
import com.javasito.javasito.common.domain.PaginationResult;
import com.javasito.javasito.product.domain.entity.Product;
import com.javasito.javasito.product.domain.entity.ProductFilter;

import java.util.Optional;

public interface ProductRepository {

    Product upsert(Product product);

    Optional<Product> findById(Long id);

    PaginationResult<Product> findAll(PaginationQuery paginationQuery, ProductFilter productFilter);

    void deleteById(Long id);
}
