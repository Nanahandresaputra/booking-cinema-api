package com.bookingcinema.api.dto.external;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@ConfigurationProperties(prefix = "r2")
public class CloudfareR2PropertiesDto {
    @Value("${r2.endpoint}")
    private String endpoint;
    
    @Value("${r2.access-key}")
    private String accessKey;

    @Value("${r2.secret-key}")
    private String secretKey;
    
    @Value("${r2.bucket-name}")
    private String bucketName;
    
    @Value("${r2.public-url}")
    private String publicUrl;
}
