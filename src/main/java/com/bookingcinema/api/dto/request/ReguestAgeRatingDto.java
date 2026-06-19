 package com.bookingcinema.api.dto.request;

import org.springframework.web.multipart.MultipartFile;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReguestAgeRatingDto {
    @NotNull(groups = OnCreate.class)
    private String name;

    @NotNull(groups = OnCreate.class)
    private String code;

    @NotNull(groups = OnCreate.class)
    MultipartFile logo;

}