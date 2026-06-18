package com.bookingcinema.api.dto.common;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WebResponseDto<T> {
    private int respCode;
    private String message;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int pageNo;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int pageSize;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private long total;
    
    private T data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String token;
}
