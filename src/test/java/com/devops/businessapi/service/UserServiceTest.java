package com.devops.businessapi.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.devops.businessapi.exception.ResourceAlreadyExistsException;
import com.devops.businessapi.exception.ResourceNotFoundException;
import com.devops.businessapi.model.User;
import com.devops.businessapi.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for UserService.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

  @Mock
  private UserRepository userRepository;

  @InjectMocks
  private UserService userService;

  private User testUser;

  @BeforeEach
  void setUp() {
    testUser = new User();
    testUser.setUserId(1L);
    testUser.setUserName("John Doe");
    testUser.setEmail("john@example.com");
    testUser.setPhone("1234567890");
    testUser.setAddress("123 Main St");
    testUser.setCity("New York");
    testUser.setState("NY");
    testUser.setZipCode("10001");
    testUser.setActive(true);
  }

  @Test
  void testGetAllUsers() {
    List<User> users = List.of(testUser);
    when(userRepository.findAll()).thenReturn(users);

    List<User> result = userService.getAllUsers();

    assertEquals(1, result.size());
    assertEquals("John Doe", result.get(0).getUserName());
    verify(userRepository, times(1)).findAll();
  }

  @Test
  void testGetUserById_Success() {
    when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

    User result = userService.getUserById(1L);

    assertNotNull(result);
    assertEquals(1L, result.getUserId());
    assertEquals("John Doe", result.getUserName());
    verify(userRepository, times(1)).findById(1L);
  }

  @Test
  void testGetUserById_NotFound() {
    when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(999L));
    verify(userRepository, times(1)).findById(999L);
  }

  @Test
  void testCreateUser_Success() {
    when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
    when(userRepository.save(any(User.class))).thenReturn(testUser);

    User result = userService.createUser(testUser);

    assertNotNull(result);
    assertEquals("john@example.com", result.getEmail());
    assertTrue(result.getActive());
    verify(userRepository, times(1)).existsByEmail("john@example.com");
    verify(userRepository, times(1)).save(any(User.class));
  }

  @Test
  void testCreateUser_EmailAlreadyExists() {
    when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

    assertThrows(ResourceAlreadyExistsException.class, () -> userService.createUser(testUser));
    verify(userRepository, times(1)).existsByEmail("john@example.com");
    verify(userRepository, times(0)).save(any(User.class));
  }

  @Test
  void testUpdateUser_Success() {
    User updatedDetails = new User();
    updatedDetails.setUserName("Jane Doe");
    updatedDetails.setPhone("9876543210");

    when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    when(userRepository.save(any(User.class))).thenReturn(testUser);

    User result = userService.updateUser(1L, updatedDetails);

    assertNotNull(result);
    assertEquals("Jane Doe", testUser.getUserName());
    verify(userRepository, times(1)).findById(1L);
    verify(userRepository, times(1)).save(any(User.class));
  }

  @Test
  void testUpdateUser_NotFound() {
    when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () ->
        userService.updateUser(999L, new User()));
    verify(userRepository, times(0)).save(any(User.class));
  }

  @Test
  void testDeleteUser_Success() {
    when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    doNothing().when(userRepository).delete(any(User.class));

    userService.deleteUser(1L);

    verify(userRepository, times(1)).findById(1L);
    verify(userRepository, times(1)).delete(any(User.class));
  }

  @Test
  void testDeleteUser_NotFound() {
    when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> userService.deleteUser(999L));
    verify(userRepository, times(0)).delete(any(User.class));
  }

  @Test
  void testGetActiveUsers() {
    List<User> activeUsers = List.of(testUser);
    when(userRepository.findAllActiveUsers()).thenReturn(activeUsers);

    List<User> result = userService.getActiveUsers();

    assertEquals(1, result.size());
    assertTrue(result.get(0).getActive());
    verify(userRepository, times(1)).findAllActiveUsers();
  }

  @Test
  void testGetUsersByCity() {
    List<User> usersInCity = List.of(testUser);
    when(userRepository.findByCity("New York")).thenReturn(usersInCity);

    List<User> result = userService.getUsersByCity("New York");

    assertEquals(1, result.size());
    assertEquals("New York", result.get(0).getCity());
    verify(userRepository, times(1)).findByCity("New York");
  }

  @Test
  void testGetUserByEmail_Success() {
    when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(testUser));

    User result = userService.getUserByEmail("john@example.com");

    assertNotNull(result);
    assertEquals("john@example.com", result.getEmail());
    verify(userRepository, times(1)).findByEmail("john@example.com");
  }

  @Test
  void testGetUserByEmail_NotFound() {
    when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () ->
        userService.getUserByEmail("nonexistent@example.com"));
    verify(userRepository, times(1)).findByEmail("nonexistent@example.com");
  }
}
