package com.app.whatsappbot.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorResponse> buildErrorResponse(Exception ex, HttpStatus status, HttpServletRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                ex.getMessage(),
                status.value(),
                LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
        return buildErrorResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR, request);
    }

    @ExceptionHandler(VerifyTokenException.class)
    public ResponseEntity<ErrorResponse> handlerVerifyTokenException(
            VerifyTokenException verifyTokenException,
            HttpServletRequest request) {

        return buildErrorResponse(verifyTokenException, HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler(SendMessageException.class)
    public ResponseEntity<ErrorResponse> handlerSendMessageException(
            SendMessageException sendMessageException,
            HttpServletRequest request
    ) {
        return buildErrorResponse(sendMessageException, HttpStatus.BAD_REQUEST, request);
    }
}
