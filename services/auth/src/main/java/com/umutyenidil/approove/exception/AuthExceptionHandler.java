package com.umutyenidil.approove.exception;

import com.umutyenidil.approove.dto.response.ErrorDetailDTO;
import com.umutyenidil.approove.dto.response.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthExceptionHandler {

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ErrorResponseDTO> handleInternalServerException(
            InternalServerException ex,
            HttpServletRequest request) {

        ErrorResponseDTO errorResponse = ErrorResponseDTO.of(
                ErrorDetailDTO.builder()
                        .type(ErrorDetailDTO.ErrorType.SERVER)
                        .subject("SERVER")
                        .message("Something went wrong on the server, please try again.")
                        .build()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGlobalException(
            Exception ex,
            HttpServletRequest request) {

        ErrorResponseDTO errorResponse = ErrorResponseDTO.of(
                ErrorDetailDTO.builder()
                        .type(ErrorDetailDTO.ErrorType.SERVER)
                        .subject("SERVER")
                        .message("An unexpected error occurred. Please contact support if the problem persists.")
                        .build()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
