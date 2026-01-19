package com.devops.businessapi.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

/**
 * Global exception handler for REST API.
 * Handles common exceptions and returns consistent error responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Handle ResourceNotFoundException.
   *
   * @param ex the exception
   * @param request the web request
   * @return ResponseEntity with error details
   */
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleResourceNotFound(
      ResourceNotFoundException ex, WebRequest request) {
    ErrorResponse errorResponse = new ErrorResponse(
        "404",
        ex.getMessage(),
        LocalDateTime.now(),
        request.getDescription(false).replace("uri=", "")
    );
    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  /**
   * Handle ResourceAlreadyExistsException.
   *
   * @param ex the exception
   * @param request the web request
   * @return ResponseEntity with error details
   */
  @ExceptionHandler(ResourceAlreadyExistsException.class)
  public ResponseEntity<ErrorResponse> handleResourceAlreadyExists(
      ResourceAlreadyExistsException ex, WebRequest request) {
    ErrorResponse errorResponse = new ErrorResponse(
        "409",
        ex.getMessage(),
        LocalDateTime.now(),
        request.getDescription(false).replace("uri=", "")
    );
    return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
  }

  /**
   * Handle general exceptions.
   *
   * @param ex the exception
   * @param request the web request
   * @return ResponseEntity with error details
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGlobalException(
      Exception ex, WebRequest request) {
    ErrorResponse errorResponse = new ErrorResponse(
        "500",
        "An internal server error occurred: " + ex.getMessage(),
        LocalDateTime.now(),
        request.getDescription(false).replace("uri=", "")
    );
    return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
