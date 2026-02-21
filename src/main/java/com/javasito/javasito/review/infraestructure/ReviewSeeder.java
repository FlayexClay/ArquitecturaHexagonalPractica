package com.javasito.javasito.review.infraestructure;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ReviewSeeder implements CommandLineRunner {

    private final QueryReviewRepository reviewRepository;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        long count = reviewRepository.count();

        if (count == 0) {
            Resource resource = resourceLoader.getResource("classpath:reviews.json");

            List<ReviewEntity> reviewEntities = objectMapper.readValue(resource.getInputStream(), new TypeReference<>() {
            });

            reviewRepository.saveAll(reviewEntities);
        }
    }
}
