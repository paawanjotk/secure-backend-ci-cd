package com.devops.businessapi.exception;

/**
 * Exception thrown when a requested resource is not found.
 */
public class ResourceNotFoundException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  /**
   * Constructor with message.
   *
   * @param message the exception message
   */
  public ResourceNotFoundException(String message) {
    super(message);
  }

  /**
   * Constructor with message and cause.
   *
   * @param message the exception message
   * @param cause the cause of the exception
   */
  public ResourceNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }
}
