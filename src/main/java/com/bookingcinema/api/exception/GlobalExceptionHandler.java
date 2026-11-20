package com.bookingcinema.api.exception;

import java.nio.charset.StandardCharsets;
import javax.naming.AuthenticationException;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.util.ContentCachingRequestWrapper;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.UnexpectedTypeException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public WebResponseDto<String> exception(DataIntegrityViolationException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public WebResponseDto<String> exception(ConstraintViolationException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public WebResponseDto<String> exception(HttpMessageNotReadableException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public WebResponseDto<String> exception(MethodArgumentNotValidException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public WebResponseDto<String> exception(ResourceNotFoundException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.NOT_FOUND.value()).message(
                ConstantValue.ERROR_MESSAGE.NOT_FOUND.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    public WebResponseDto<String> exception(IllegalArgumentException exception, HttpServletRequest request) {

        String requestBody = getRequestBody(request);

        log.error("Exception occurred at URI: {} | Body: {} | Error: {}",
                request.getRequestURI(), requestBody, exception.getMessage(), exception);

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(UnexpectedTypeException.class)
    public WebResponseDto<String> exception(UnexpectedTypeException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value()).message(
                ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue())
                .build();
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(AuthenticationException.class)
    public WebResponseDto<String> exception(AuthenticationException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.UNAUTHORIZED.value())
                .message(ConstantValue.ERROR_MESSAGE.UNAUTHORIZED.getValue()).build();
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(BadCredentialsException.class)
    public WebResponseDto<String> exception(BadCredentialsException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.UNAUTHORIZED.value())
                .message(ConstantValue.ERROR_MESSAGE.INVALID_CREDENTIAL.getValue()).build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(NoResourceFoundException.class)
    public WebResponseDto<String> exception(NoResourceFoundException exception) {

        return WebResponseDto.<String>builder().respCode(HttpStatus.BAD_REQUEST.value())
                .message(ConstantValue.ERROR_MESSAGE.BAD_REQUEST.getValue()).build();
    }

    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler(InsufficientAuthenticationException.class)
    public WebResponseDto<String> exception(InsufficientAuthenticationException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.FORBIDDEN.value())
                .message(ConstantValue.ERROR_MESSAGE.FORBIDDEN.getValue()).build();
    }

    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler(AuthorizationDeniedException.class)
    public WebResponseDto<String> exception(AuthorizationDeniedException exception) {
        return WebResponseDto.<String>builder().respCode(HttpStatus.FORBIDDEN.value())
                .message(ConstantValue.ERROR_MESSAGE.FORBIDDEN.getValue()).build();
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(InvalidStatusException.class)
    public WebResponseDto<String> exception(InvalidStatusException exception) {

        log.error(exception.getClass().getName());

        return WebResponseDto.<String>builder().respCode(HttpStatus.CONFLICT.value())
                .message(ConstantValue.ERROR_MESSAGE.INVALID_STATUS_GENERAL.getValue()).build();
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public WebResponseDto<String> exception(Exception exception) {

        log.error(exception.getClass().getName());

        return WebResponseDto.<String>builder().respCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(ConstantValue.ERROR_MESSAGE.INTERNAL_SERVER_ERROR.getValue()).build();
    }

    private String getRequestBody(HttpServletRequest request) {
        // Check if the request is our cached wrapper
        if (request instanceof ContentCachingRequestWrapper wrapper) {
            byte[] buf = wrapper.getContentAsByteArray();
            if (buf.length > 0) {
                return new String(buf, 0, buf.length, StandardCharsets.UTF_8);
            }
        }
        return "[unknown or empty]";
    }

}
