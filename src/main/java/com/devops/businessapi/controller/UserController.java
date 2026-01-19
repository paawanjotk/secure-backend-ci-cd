package com.devops.businessapi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.devops.businessapi.model.User;
import com.devops.businessapi.service.UserService;

/**
 * REST Controller for User entity.
 * Provides endpoints for user management operations.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

  private static final Logger logger = LoggerFactory.getLogger(UserController.class);

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  /**
   * Get all users.
   *
   * @return List of all users
   */
  @GetMapping
  public ResponseEntity<List<User>> getAllUsers() {
    logger.info("GET /api/users - Fetching all users");
    List<User> users = userService.getAllUsers();
    return ResponseEntity.ok(users);
  }

  /**
   * Get user by ID.
   *
   * @param userId the user ID
   * @return User object
   */
  @GetMapping("/{userId}")
  public ResponseEntity<User> getUserById(@PathVariable Long userId) {
    logger.info("GET /api/users/{} - Fetching user by ID", userId);
    User user = userService.getUserById(userId);
    return ResponseEntity.ok(user);
  }

  /**
   * Create a new user.
   *
   * @param user the user object to create
   * @return Created user object
   */
  @PostMapping
  public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
    logger.info("POST /api/users - Creating new user with email: {}", user.getEmail());
    User createdUser = userService.createUser(user);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
  }

  /**
   * Update user by ID.
   *
   * @param userId the user ID
   * @param userDetails the updated user details
   * @return Updated user object
   */
  @PutMapping("/{userId}")
  public ResponseEntity<User> updateUser(
      @PathVariable Long userId, @Valid @RequestBody User userDetails) {
    logger.info("PUT /api/users/{} - Updating user", userId);
    User updatedUser = userService.updateUser(userId, userDetails);
    return ResponseEntity.ok(updatedUser);
  }

  /**
   * Delete user by ID.
   *
   * @param userId the user ID
   * @return No content response
   */
  @DeleteMapping("/{userId}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
    logger.info("DELETE /api/users/{} - Deleting user", userId);
    userService.deleteUser(userId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Get all active users.
   *
   * @return List of active users
   */
  @GetMapping("/active/all")
  public ResponseEntity<List<User>> getActiveUsers() {
    logger.info("GET /api/users/active/all - Fetching active users");
    List<User> users = userService.getActiveUsers();
    return ResponseEntity.ok(users);
  }

  /**
   * Get users by city.
   *
   * @param city the city name
   * @return List of users in the city
   */
  @GetMapping("/city/{city}")
  public ResponseEntity<List<User>> getUsersByCity(@PathVariable String city) {
    logger.info("GET /api/users/city/{} - Fetching users in city", city);
    List<User> users = userService.getUsersByCity(city);
    return ResponseEntity.ok(users);
  }

  /**
   * Get users by state.
   *
   * @param state the state name
   * @return List of users in the state
   */
  @GetMapping("/state/{state}")
  public ResponseEntity<List<User>> getUsersByState(@PathVariable String state) {
    logger.info("GET /api/users/state/{} - Fetching users in state", state);
    List<User> users = userService.getUsersByState(state);
    return ResponseEntity.ok(users);
  }

  /**
   * Get user by email.
   *
   * @param email the user's email
   * @return User object
   */
  @GetMapping("/email")
  public ResponseEntity<User> getUserByEmail(@RequestParam String email) {
    logger.info("GET /api/users/email?email={} - Fetching user by email", email);
    User user = userService.getUserByEmail(email);
    return ResponseEntity.ok(user);
  }
}
