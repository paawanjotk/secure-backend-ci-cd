package com.devops.businessapi.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.devops.businessapi.config.TestSecurityConfig;
import com.devops.businessapi.model.User;
import com.devops.businessapi.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for UserController.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(TestSecurityConfig.class)
class UserControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private UserService userService;

  @Autowired
  private ObjectMapper objectMapper;

  private User testUser;

  @BeforeEach
  void setUp() {
    testUser = new User();
    testUser.setUserId(1L);
    testUser.setUserName("John Doe");
    testUser.setEmail("john@example.com");
    testUser.setPhone("1234567890");
    testUser.setCity("New York");
    testUser.setState("NY");
  }

  @Test
  void testGetAllUsers() throws Exception {
    List<User> users = List.of(testUser);
    when(userService.getAllUsers()).thenReturn(users);

    mockMvc.perform(get("/api/users")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(1)))
        .andExpect(jsonPath("$[0].email").value("john@example.com"));
  }

  @Test
  void testGetUserById() throws Exception {
    when(userService.getUserById(1L)).thenReturn(testUser);

    mockMvc.perform(get("/api/users/1")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.userId").value(1))
        .andExpect(jsonPath("$.email").value("john@example.com"));
  }

  @Test
  void testCreateUser() throws Exception {
    when(userService.createUser(any(User.class))).thenReturn(testUser);

    mockMvc.perform(post("/api/users")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(testUser)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.email").value("john@example.com"));
  }

  @Test
  void testUpdateUser() throws Exception {
    when(userService.updateUser(anyLong(), any(User.class))).thenReturn(testUser);

    mockMvc.perform(put("/api/users/1")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(testUser)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.email").value("john@example.com"));
  }

  @Test
  void testDeleteUser() throws Exception {
    doNothing().when(userService).deleteUser(1L);

    mockMvc.perform(delete("/api/users/1")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isNoContent());
  }

  @Test
  void testGetActiveUsers() throws Exception {
    List<User> activeUsers = List.of(testUser);
    when(userService.getActiveUsers()).thenReturn(activeUsers);

    mockMvc.perform(get("/api/users/active/all")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(1)));
  }

  @Test
  void testGetUsersByCity() throws Exception {
    List<User> users = List.of(testUser);
    when(userService.getUsersByCity("New York")).thenReturn(users);

    mockMvc.perform(get("/api/users/city/New York")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(1)))
        .andExpect(jsonPath("$[0].city").value("New York"));
  }

  @Test
  void testGetUserByEmail() throws Exception {
    when(userService.getUserByEmail("john@example.com")).thenReturn(testUser);

    mockMvc.perform(get("/api/users/email")
        .param("email", "john@example.com")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.email").value("john@example.com"));
  }
}
