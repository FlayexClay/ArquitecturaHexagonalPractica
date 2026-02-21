package com.javasito.javasito.product.application.command.create;

import com.javasito.javasito.product.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateProductResponse {

    private Product product;

}
