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

import com.devops.businessapi.model.Order;
import com.devops.businessapi.service.OrderService;

/**
 * REST Controller for Order entity.
 * Provides endpoints for order management operations.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

  private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  /**
   * Get all orders.
   *
   * @return List of all orders
   */
  @GetMapping
  public ResponseEntity<List<Order>> getAllOrders() {
    logger.info("GET /api/orders - Fetching all orders");
    List<Order> orders = orderService.getAllOrders();
    return ResponseEntity.ok(orders);
  }

  /**
   * Get order by ID.
   *
   * @param orderId the order ID
   * @return Order object
   */
  @GetMapping("/{orderId}")
  public ResponseEntity<Order> getOrderById(@PathVariable Long orderId) {
    logger.info("GET /api/orders/{} - Fetching order by ID", orderId);
    Order order = orderService.getOrderById(orderId);
    return ResponseEntity.ok(order);
  }

  /**
   * Create a new order.
   *
   * @param order the order object to create
   * @return Created order object
   */
  @PostMapping
  public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
    logger.info("POST /api/orders - Creating new order for user ID: {}",
        order.getUser().getUserId());
    Order createdOrder = orderService.createOrder(order);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
  }

  /**
   * Update order by ID.
   *
   * @param orderId the order ID
   * @param orderDetails the updated order details
   * @return Updated order object
   */
  @PutMapping("/{orderId}")
  public ResponseEntity<Order> updateOrder(
      @PathVariable Long orderId, @Valid @RequestBody Order orderDetails) {
    logger.info("PUT /api/orders/{} - Updating order", orderId);
    Order updatedOrder = orderService.updateOrder(orderId, orderDetails);
    return ResponseEntity.ok(updatedOrder);
  }

  /**
   * Delete order by ID.
   *
   * @param orderId the order ID
   * @return No content response
   */
  @DeleteMapping("/{orderId}")
  public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId) {
    logger.info("DELETE /api/orders/{} - Deleting order", orderId);
    orderService.deleteOrder(orderId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Get orders by user ID.
   *
   * @param userId the user ID
   * @return List of orders for the user
   */
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<Order>> getOrdersByUserId(@PathVariable Long userId) {
    logger.info("GET /api/orders/user/{} - Fetching orders for user", userId);
    List<Order> orders = orderService.getOrdersByUserId(userId);
    return ResponseEntity.ok(orders);
  }

  /**
   * Get orders by status.
   *
   * @param status the order status
   * @return List of orders with the specified status
   */
  @GetMapping("/status/{status}")
  public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable String status) {
    logger.info("GET /api/orders/status/{} - Fetching orders by status", status);
    List<Order> orders = orderService.getOrdersByStatus(status);
    return ResponseEntity.ok(orders);
  }

  /**
   * Get order by order number.
   *
   * @param orderNumber the order number
   * @return Order object
   */
  @GetMapping("/number")
  public ResponseEntity<Order> getOrderByOrderNumber(@RequestParam String orderNumber) {
    logger.info("GET /api/orders/number?orderNumber={} - Fetching order by number",
        orderNumber);
    Order order = orderService.getOrderByOrderNumber(orderNumber);
    return ResponseEntity.ok(order);
  }
}
