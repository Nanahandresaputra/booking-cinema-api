package com.bookingcinema.api.utils;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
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

    public <R> Mono<R> getData(String url, Class<R> responseType, @Nullable Map<String, String> headers) {
        return webClient.get()
                .uri(url)
                .headers(h -> {
                    if (headers != null)
                        headers.forEach(h::set);
                })
                .retrieve()
                .bodyToMono(responseType);
    }

    public <T, R> Mono<R> postData(String url, T bodyRequest, Class<R> responseType,
            @Nullable Map<String, String> headers) {
        return webClient.post()
                .uri(url)
                .headers(h -> {
                    if (headers != null)
                        headers.forEach(h::set);
                })
                .bodyValue(bodyRequest)
                .retrieve()
                .bodyToMono(responseType);
    }

    public <T, R> Mono<R> patchData(String url, T bodyRequest, Class<R> responseType,
            @Nullable Map<String, String> headers) {
        return webClient.patch()
                .uri(url)
                .headers(h -> {
                    if (headers != null)
                        headers.forEach(h::set);
                })
                .bodyValue(bodyRequest)
                .retrieve()
                .bodyToMono(responseType);
    }
}
