package com.devops.businessapi.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Error response structure for API error responses.
 */
@Data
@AllArgsConstructor
public class ErrorResponse {

  private String status;
  private String message;
  private LocalDateTime timestamp;
  private String path;
}
