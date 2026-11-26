package com.bookingcinema.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "xendit")
public class XenditProperties {
    @Value("${xendit.baseurl}")
    public String baseUrl;

    @Value("${xendit.url-prefix-v2}")
    public String urlPrefixV2;

    @Value("${xendit.api-secret}")
    public String apiSecret;

    @Value("${xendit.username}")
    public String username;

    @Value("${xendit.invoice-endpoint}")
    public String invoiceEndpoint;

    @Value("${xendit.transaction-endpoint}")
    public String transactionEndpoint;

}
