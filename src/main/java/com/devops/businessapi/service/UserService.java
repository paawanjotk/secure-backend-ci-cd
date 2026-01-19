package com.devops.businessapi.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devops.businessapi.exception.ResourceAlreadyExistsException;
import com.devops.businessapi.exception.ResourceNotFoundException;
import com.devops.businessapi.model.User;
import com.devops.businessapi.repository.UserRepository;

/**
 * Service class for User entity.
 * Contains business logic for user operations.
 */
@Service
@Transactional
public class UserService {

  private static final Logger logger = LoggerFactory.getLogger(UserService.class);

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  /**
   * Get all users.
   *
   * @return list of all users
   */
  public List<User> getAllUsers() {
    logger.debug("Fetching all users");
    return userRepository.findAll();
  }

  /**
   * Get user by ID.
   *
   * @param userId the user ID
   * @return User if found
   * @throws ResourceNotFoundException if user not found
   */
  public User getUserById(Long userId) {
    logger.debug("Fetching user with ID: {}", userId);
    return userRepository.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "User not found with ID: " + userId));
  }

  /**
   * Create a new user.
   *
   * @param user the user to create
   * @return created user
   * @throws ResourceAlreadyExistsException if email already exists
   */
  public User createUser(User user) {
    logger.info("Creating new user with email: {}", user.getEmail());

    if (userRepository.existsByEmail(user.getEmail())) {
      throw new ResourceAlreadyExistsException(
          "User already exists with email: " + user.getEmail());
    }

    user.setCreatedAt(LocalDateTime.now());
    user.setUpdatedAt(LocalDateTime.now());
    user.setActive(true);

    User savedUser = userRepository.save(user);
    logger.info("User created successfully with ID: {}", savedUser.getUserId());
    return savedUser;
  }

  /**
   * Update an existing user.
   *
   * @param userId the user ID
   * @param userDetails the updated user details
   * @return updated user
   * @throws ResourceNotFoundException if user not found
   */
  public User updateUser(Long userId, User userDetails) {
    logger.info("Updating user with ID: {}", userId);

    User user = getUserById(userId);

    if (userDetails.getUserName() != null) {
      user.setUserName(userDetails.getUserName());
    }
    if (userDetails.getEmail() != null
        && !userDetails.getEmail().equals(user.getEmail())) {
      if (userRepository.existsByEmail(userDetails.getEmail())) {
        throw new ResourceAlreadyExistsException(
            "Email already in use: " + userDetails.getEmail());
      }
      user.setEmail(userDetails.getEmail());
    }
    if (userDetails.getPhone() != null) {
      user.setPhone(userDetails.getPhone());
    }
    if (userDetails.getAddress() != null) {
      user.setAddress(userDetails.getAddress());
    }
    if (userDetails.getCity() != null) {
      user.setCity(userDetails.getCity());
    }
    if (userDetails.getState() != null) {
      user.setState(userDetails.getState());
    }
    if (userDetails.getZipCode() != null) {
      user.setZipCode(userDetails.getZipCode());
    }

    user.setUpdatedAt(LocalDateTime.now());
    User updatedUser = userRepository.save(user);
    logger.info("User updated successfully with ID: {}", userId);
    return updatedUser;
  }

  /**
   * Delete a user.
   *
   * @param userId the user ID
   * @throws ResourceNotFoundException if user not found
   */
  public void deleteUser(Long userId) {
    logger.info("Deleting user with ID: {}", userId);

    User user = getUserById(userId);
    userRepository.delete(user);
    logger.info("User deleted successfully with ID: {}", userId);
  }

  /**
   * Get all active users.
   *
   * @return list of active users
   */
  public List<User> getActiveUsers() {
    logger.debug("Fetching all active users");
    return userRepository.findAllActiveUsers();
  }

  /**
   * Get users by city.
   *
   * @param city the city name
   * @return list of users in the city
   */
  public List<User> getUsersByCity(String city) {
    logger.debug("Fetching users in city: {}", city);
    return userRepository.findByCity(city);
  }

  /**
   * Get users by state.
   *
   * @param state the state name
   * @return list of users in the state
   */
  public List<User> getUsersByState(String state) {
    logger.debug("Fetching users in state: {}", state);
    return userRepository.findByState(state);
  }

  /**
   * Get user by email.
   *
   * @param email the user's email
   * @return User if found
   * @throws ResourceNotFoundException if user not found
   */
  public User getUserByEmail(String email) {
    logger.debug("Fetching user with email: {}", email);
    return userRepository.findByEmail(email)
        .orElseThrow(() -> new ResourceNotFoundException(
            "User not found with email: " + email));
  }
}
