package com.devops.businessapi.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.devops.businessapi.exception.ResourceNotFoundException;
import com.devops.businessapi.model.Order;
import com.devops.businessapi.model.User;
import com.devops.businessapi.repository.OrderRepository;
import com.devops.businessapi.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for OrderService.
 */
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

  @Mock
  private OrderRepository orderRepository;

  @Mock
  private UserRepository userRepository;

  @InjectMocks
  private OrderService orderService;

  private Order testOrder;
  private User testUser;

  @BeforeEach
  void setUp() {
    testUser = new User();
    testUser.setUserId(1L);
    testUser.setUserName("John Doe");
    testUser.setEmail("john@example.com");

    testOrder = new Order();
    testOrder.setOrderId(1L);
    testOrder.setOrderNumber("ORD-001");
    testOrder.setUser(testUser);
    testOrder.setTotalAmount(new BigDecimal("100.00"));
    testOrder.setStatus("PENDING");
  }

  @Test
  void testGetAllOrders() {
    List<Order> orders = List.of(testOrder);
    when(orderRepository.findAll()).thenReturn(orders);

    List<Order> result = orderService.getAllOrders();

    assertEquals(1, result.size());
    assertEquals("ORD-001", result.get(0).getOrderNumber());
    verify(orderRepository, times(1)).findAll();
  }

  @Test
  void testGetOrderById_Success() {
    when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

    Order result = orderService.getOrderById(1L);

    assertNotNull(result);
    assertEquals(1L, result.getOrderId());
    assertEquals("ORD-001", result.getOrderNumber());
    verify(orderRepository, times(1)).findById(1L);
  }

  @Test
  void testGetOrderById_NotFound() {
    when(orderRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> orderService.getOrderById(999L));
    verify(orderRepository, times(1)).findById(999L);
  }

  @Test
  void testCreateOrder_Success() {
    when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

    Order result = orderService.createOrder(testOrder);

    assertNotNull(result);
    assertEquals("PENDING", result.getStatus());
    verify(userRepository, times(1)).findById(1L);
    verify(orderRepository, times(1)).save(any(Order.class));
  }

  @Test
  void testCreateOrder_UserNotFound() {
    when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> orderService.createOrder(testOrder));
    verify(orderRepository, times(0)).save(any(Order.class));
  }

  @Test
  void testUpdateOrder_Success() {
    Order updatedDetails = new Order();
    updatedDetails.setStatus("COMPLETED");

    when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
    when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

    Order result = orderService.updateOrder(1L, updatedDetails);

    assertNotNull(result);
    verify(orderRepository, times(1)).findById(1L);
    verify(orderRepository, times(1)).save(any(Order.class));
  }

  @Test
  void testDeleteOrder_Success() {
    when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

    orderService.deleteOrder(1L);

    verify(orderRepository, times(1)).findById(1L);
    verify(orderRepository, times(1)).delete(any(Order.class));
  }

  @Test
  void testGetOrdersByUserId_Success() {
    List<Order> orders = List.of(testOrder);
    when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    when(orderRepository.findByUserId(1L)).thenReturn(orders);

    List<Order> result = orderService.getOrdersByUserId(1L);

    assertEquals(1, result.size());
    verify(orderRepository, times(1)).findByUserId(1L);
  }

  @Test
  void testGetOrdersByStatus() {
    List<Order> orders = List.of(testOrder);
    when(orderRepository.findByStatus("PENDING")).thenReturn(orders);

    List<Order> result = orderService.getOrdersByStatus("PENDING");

    assertEquals(1, result.size());
    assertEquals("PENDING", result.get(0).getStatus());
    verify(orderRepository, times(1)).findByStatus("PENDING");
  }

  @Test
  void testGetOrderByOrderNumber_Success() {
    when(orderRepository.findByOrderNumber("ORD-001")).thenReturn(Optional.of(testOrder));

    Order result = orderService.getOrderByOrderNumber("ORD-001");

    assertNotNull(result);
    assertEquals("ORD-001", result.getOrderNumber());
    verify(orderRepository, times(1)).findByOrderNumber("ORD-001");
  }
}
