package com.javasito.javasito.product.application.query.getAll;

import com.javasito.javasito.common.application.mediator.Request;
import com.javasito.javasito.common.domain.PaginationQuery;
import com.javasito.javasito.product.domain.entity.ProductFilter;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetAllProductRequest implements Request<GetAllProductResponse> {

    PaginationQuery paginationQuery;

    ProductFilter productFilter;
}
