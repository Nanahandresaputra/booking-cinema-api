package com.bookingcinema.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.apache.catalina.connector.Response;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;

import com.bookingcinema.api.dto.common.WebResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public WebResponseDto<String> exception(ConstraintViolationException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message("Bad Request").build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({ DataIntegrityViolationException.class, ConstraintViolationException.class,
            HttpMessageNotReadableException.class, MethodArgumentNotValidException.class })
    public WebResponseDto<String> exception(RuntimeException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(exception.getMessage())
                .build();
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public WebResponseDto<String> exception(Exception exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(exception.getMessage()).build();
    }

}
