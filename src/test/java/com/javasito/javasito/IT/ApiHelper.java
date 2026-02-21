package com.javasito.javasito.IT;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.client.RestTemplateBuilder;

@TestConfiguration
public class ApiHelper {

    public TestRestTemplate getRestTemplate() {
        return new TestRestTemplate(new RestTemplateBuilder()
                .basicAuthentication("spring", "spring")
                .connectTimeout(java.time.Duration.ofSeconds(10))
        );

    }

}
