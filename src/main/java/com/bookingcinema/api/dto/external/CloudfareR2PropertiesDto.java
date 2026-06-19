package com.bookingcinema.api.dto.external;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@ConfigurationProperties(prefix = "r2")
public class CloudfareR2PropertiesDto {
    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String bucketName;
}
