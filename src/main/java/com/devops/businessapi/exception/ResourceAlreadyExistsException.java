package com.devops.businessapi.exception;

/**
 * Exception thrown when a resource already exists.
 */
public class ResourceAlreadyExistsException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  /**
   * Constructor with message.
   *
   * @param message the exception message
   */
  public ResourceAlreadyExistsException(String message) {
    super(message);
  }

  /**
   * Constructor with message and cause.
   *
   * @param message the exception message
   * @param cause the cause of the exception
   */
  public ResourceAlreadyExistsException(String message, Throwable cause) {
    super(message, cause);
  }
}
