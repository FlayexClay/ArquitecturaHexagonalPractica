package com.javasito.javasito.product.application.query.getById;

import com.javasito.javasito.product.domain.entity.Product;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetProductByIdResponse {

    private Product product;

}
