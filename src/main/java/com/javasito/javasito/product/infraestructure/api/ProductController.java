package com.javasito.javasito.product.infraestructure.api;

import com.javasito.javasito.common.application.mediator.Mediator;
import com.javasito.javasito.common.domain.PaginationQuery;
import com.javasito.javasito.common.domain.PaginationResult;
import com.javasito.javasito.product.application.command.create.CreateProductRequest;
import com.javasito.javasito.product.application.command.create.CreateProductResponse;
import com.javasito.javasito.product.application.command.delete.DeleteProductRequest;
import com.javasito.javasito.product.application.command.update.UpdateProductRequest;
import com.javasito.javasito.product.application.query.getAll.GetAllProductRequest;
import com.javasito.javasito.product.application.query.getAll.GetAllProductResponse;
import com.javasito.javasito.product.application.query.getById.GetProductByIdRequest;
import com.javasito.javasito.product.application.query.getById.GetProductByIdResponse;
import com.javasito.javasito.product.domain.entity.Product;
import com.javasito.javasito.product.domain.entity.ProductFilter;
import com.javasito.javasito.product.infraestructure.api.dto.CreateProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.ProductDto;
import com.javasito.javasito.product.infraestructure.api.dto.UpdateProductDto;
import com.javasito.javasito.product.infraestructure.api.mapper.ProductMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Product", description = "Product API")
@RequestMapping("/api/v1/products")
public class ProductController implements ProductApi {

    private final Mediator mediator;

    private final ProductMapper productMapper;

    @Operation(summary = "Get all products", description = "Retrieve a list of all products")
    @GetMapping("")
    public ResponseEntity<PaginationResult<ProductDto>> getAllProducts(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Double priceMin,
            @RequestParam(required = false) Double priceMax
    ) {

        log.info("Received request to get all products with pageSize: {}", pageSize);

        PaginationQuery paginationQuery = new PaginationQuery(pageNumber, pageSize, sortBy, direction);

        ProductFilter productFilter = new ProductFilter(name, description, priceMin, priceMax);

        GetAllProductRequest getAllProductRequest = new GetAllProductRequest(paginationQuery, productFilter);

        GetAllProductResponse response = mediator.dispatch(getAllProductRequest);

        PaginationResult<Product> productsPage = response.getProductsPage();

        PaginationResult<ProductDto> productsDtoPagination = new PaginationResult<>(
                productsPage.getContent().stream().map(productMapper::mapToProductDto).toList(),
                productsPage.getPage(),
                productsPage.getSize(),
                productsPage.getTotalPages(),
                productsPage.getTotalElements()
        );
        return ResponseEntity.ok(productsDtoPagination);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductId(@PathVariable Long id) {

        GetProductByIdResponse response = mediator.dispatch(new GetProductByIdRequest(id));

        ProductDto productDto = productMapper.mapToProductDto(response.getProduct());

        return ResponseEntity.ok(productDto);
    }

    @PostMapping("")
    public ResponseEntity<Void> saveProduct(@ModelAttribute @Valid CreateProductDto productDto) {

        log.info("Received request to create product with name: {}", productDto.getName());

        CreateProductRequest request = productMapper.mapToCreateProductRequest(productDto);

        CreateProductResponse response = mediator.dispatch(request);

        Product product = response.getProduct();

        log.info("Created product with id: {}", product.getId());

        return ResponseEntity.created(URI.create("/api/v1/products/".concat(product.getId().toString()))).build();
    }


    @PutMapping("")
    public ResponseEntity<Void> updateProduct(@RequestBody @Valid UpdateProductDto productDto) {

        UpdateProductRequest request = productMapper.mapToUpdateProductRequest(productDto);

        mediator.dispatch(request);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        mediator.dispatchAsync(new DeleteProductRequest(id));
        return ResponseEntity.noContent().build();
    }

}
