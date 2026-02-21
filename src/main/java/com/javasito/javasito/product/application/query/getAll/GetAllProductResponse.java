package com.javasito.javasito.product.application.query.getAll;

import com.javasito.javasito.common.domain.PaginationResult;
import com.javasito.javasito.product.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetAllProductResponse {

    private PaginationResult<Product> productsPage;

}
