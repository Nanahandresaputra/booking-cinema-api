package com.bookingcinema.api.config;

import java.net.URI;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bookingcinema.api.dto.external.CloudfareR2PropertiesDto;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.http.apache.ApacheHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

@Configuration
@EnableConfigurationProperties(CloudfareR2PropertiesDto.class)
public class CloudfareR2Config {

    private final CloudfareR2PropertiesDto cloudfareR2Properties;

    public CloudfareR2Config(CloudfareR2PropertiesDto cloudfareR2Properties){
        this.cloudfareR2Properties = cloudfareR2Properties;
    }

    @Bean
    public S3Client s3Client() {

        S3Configuration s3Configuration = S3Configuration.builder()
                // path style is required for R2
                .pathStyleAccessEnabled(true)
                // disable AWS4 chunked uploads
                .chunkedEncodingEnabled(false)
                .build();

        return S3Client.builder()
                .httpClientBuilder(ApacheHttpClient.builder())
                .region(Region.of("auto"))
                .endpointOverride(URI.create(cloudfareR2Properties.getEndpoint()))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(cloudfareR2Properties.getAccessKey(),
                                cloudfareR2Properties.getSecretKey())))
                .serviceConfiguration(s3Configuration)
                .build();

    }

}
