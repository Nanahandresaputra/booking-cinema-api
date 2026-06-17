package com.bookingcinema.api.exception;

import java.nio.file.AccessDeniedException;

import javax.naming.AuthenticationException;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bookingcinema.api.dto.common.WebResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public WebResponseDto<String> exception(DataIntegrityViolationException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                "Bad Request.")
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public WebResponseDto<String> exception(ConstraintViolationException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                "Bad Request.")
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public WebResponseDto<String> exception(HttpMessageNotReadableException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                "Bad Request.")
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public WebResponseDto<String> exception(MethodArgumentNotValidException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                "Bad Request.")
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    public WebResponseDto<String> exception(IllegalArgumentException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                "Bad Request.")
                .build();
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(AuthenticationException.class)
    public WebResponseDto<String> exception(AuthenticationException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.UNAUTHORIZED.value())
                .message("Unauthorized").build();
    }

    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler(InsufficientAuthenticationException.class)
    public WebResponseDto<String> exception(InsufficientAuthenticationException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.FORBIDDEN.value())
                .message("Forbidden").build();
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    
    public WebResponseDto<String> exception(Exception exception) {
        log.error(exception.getClass().getTypeName());
        return WebResponseDto.<String>builder().respCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Internal Server Error").build();
    }

}
