package com.javasito.javasito.category.infraestructure;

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
public class CategorySeeder implements CommandLineRunner {

    private final QueryCategoryRepository categoryRepository;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        long count = categoryRepository.count();

        if (count == 0) {
            Resource resource = resourceLoader.getResource("classpath:categories.json");

            List<CategoryEntity> categoryEntities = objectMapper.readValue(resource.getInputStream(), new TypeReference<>() {
            });

            categoryRepository.saveAll(categoryEntities);
        }
    }
}
