package com.javasito.javasito.product.application.command.create;

import com.javasito.javasito.common.application.mediator.RequestHandler;
import com.javasito.javasito.common.infraestructure.util.FileUtils;
import com.javasito.javasito.product.domain.entity.Product;
import com.javasito.javasito.product.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateProductHandler implements RequestHandler<CreateProductRequest, CreateProductResponse> {

    private final ProductRepository productRepository;
    private final FileUtils fileUtils;

    @Override
    public CreateProductResponse handle(CreateProductRequest request) {

        log.info("Creating product");

        String uniqueFileName = fileUtils.saveProducImage(request.getFile());

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .image(uniqueFileName)
                .build();

        Product storedProduct = productRepository.upsert(product);

        log.info("Created product with id: {}", storedProduct.getId());

        return new CreateProductResponse(storedProduct);
    }


    @Override
    public Class<CreateProductRequest> getRequestType() {
        return CreateProductRequest.class;
    }
}
