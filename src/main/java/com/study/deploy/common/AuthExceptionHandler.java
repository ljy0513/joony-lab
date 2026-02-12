package com.study.deploy.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthExceptionHandler {

    /**
     *
     * */
    @ExceptionHandler({
            org.springframework.security.authentication.AuthenticationCredentialsNotFoundException.class,
            com.study.deploy.security.UnauthenticatedException.class
    })
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleUnauthenticated(Exception e) {
        return new ErrorResponse("AUTHENTICATION_REQUIRED", "로그인이 필요합니다.");
    }

    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse handleForbidden(Exception e) {
        return new ErrorResponse("ACCESS_DENIED", "권한이 없습니다.");
    }

    public record ErrorResponse(String code, String message) {}
}
