package com.bookingcinema.api.dto.request;

import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.request.validation.OnUpdate;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class RequestUserDto {
    @NotNull(groups = OnCreate.class)
    @NotBlank
    private String name;

    @NotNull(groups = OnCreate.class)
    @Email(groups = {OnCreate.class, OnUpdate.class})
    private String email;

    @NotNull(groups = OnCreate.class)
    @NotBlank
    private String password;

    private Boolean isActive;
}