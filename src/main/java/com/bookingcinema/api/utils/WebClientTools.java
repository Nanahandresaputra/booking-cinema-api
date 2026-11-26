package com.bookingcinema.api.utils;

import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.Nullable;
import reactor.core.publisher.Mono;

@Component
public class WebClientTools {

    private final WebClient webClient;

    public WebClientTools(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public <T> Mono<ResponseEntity<T>> getData(String url, Class<T> responseType,
            @Nullable Map<String, String> headers) {
        return webClient.get()
                .uri(url)
                .headers(h -> {
                    if (headers != null)
                        headers.forEach(h::set);
                })
                .retrieve()
                .toEntity(responseType);
    }

    public <T, R> Mono<ResponseEntity<R>> postData(String url, T bodyRequest, Class<R> responseType,
            @Nullable Map<String, String> headers) {
        return webClient.post()
                .uri(url)
                .headers(h -> {
                    if (headers != null)
                        headers.forEach(h::set);
                })
                .bodyValue(bodyRequest)
                .retrieve()
                .toEntity(responseType);
    }
}
