package com.example.student_consumer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${student.service.base-url}")
    private String studentServiceUrl;

    @Bean
    public RestClient restClient() {

        return RestClient.builder()
                .baseUrl(studentServiceUrl)
                .build();
    }
}

