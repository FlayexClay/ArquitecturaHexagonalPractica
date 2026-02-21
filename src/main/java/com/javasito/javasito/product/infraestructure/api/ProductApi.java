package com.javasito.javasito.product.infraestructure.api;

import com.javasito.javasito.common.domain.PaginationResult;
import com.javasito.javasito.product.infraestructure.api.dto.CreateProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.ProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.UpdateProductDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface ProductApi {

    ResponseEntity<PaginationResult<ProductDto>> getAllProducts(
            int pageNumber, int pageSize, String sortBy, String direction, String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Double priceMin,
            @RequestParam(required = false) Double priceMax
    );

    ResponseEntity<ProductDto> getProductId(@PathVariable Long id);

    ResponseEntity<Void> saveProduct(@RequestBody CreateProductDto productDto);

    ResponseEntity<Void> updateProduct(@RequestBody UpdateProductDto productDto);

    ResponseEntity<Void> deleteById(@PathVariable Long id);
}
