package com.bookingcinema.api.dto.request;

import org.springframework.web.multipart.MultipartFile;

import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class RequestAgeRatingDto {
    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String name;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String code;

    @NotNull(groups = OnCreate.class)
    private MultipartFile logo;

}