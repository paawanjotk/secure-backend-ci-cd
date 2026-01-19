package com.devops.businessapi.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devops.businessapi.exception.ResourceNotFoundException;
import com.devops.businessapi.model.Order;
import com.devops.businessapi.model.User;
import com.devops.businessapi.repository.OrderRepository;
import com.devops.businessapi.repository.UserRepository;

/**
 * Service class for Order entity.
 * Contains business logic for order operations.
 */
@Service
@Transactional
public class OrderService {

  private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

  private final OrderRepository orderRepository;
  private final UserRepository userRepository;

  public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
    this.orderRepository = orderRepository;
    this.userRepository = userRepository;
  }

  /**
   * Get all orders.
   *
   * @return list of all orders
   */
  public List<Order> getAllOrders() {
    logger.debug("Fetching all orders");
    return orderRepository.findAll();
  }

  /**
   * Get order by ID.
   *
   * @param orderId the order ID
   * @return Order if found
   * @throws ResourceNotFoundException if order not found
   */
  public Order getOrderById(Long orderId) {
    logger.debug("Fetching order with ID: {}", orderId);
    return orderRepository.findById(orderId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Order not found with ID: " + orderId));
  }

  /**
   * Create a new order.
   *
   * @param order the order to create
   * @return created order
   * @throws ResourceNotFoundException if user not found
   */
  public Order createOrder(Order order) {
    logger.info("Creating new order for user ID: {}", order.getUser().getUserId());

    User user = userRepository.findById(order.getUser().getUserId())
        .orElseThrow(() -> new ResourceNotFoundException(
            "User not found with ID: " + order.getUser().getUserId()));

    order.setUser(user);
    order.setCreatedAt(LocalDateTime.now());
    order.setUpdatedAt(LocalDateTime.now());
    if (order.getStatus() == null) {
      order.setStatus("PENDING");
    }

    Order savedOrder = orderRepository.save(order);
    logger.info("Order created successfully with ID: {}", savedOrder.getOrderId());
    return savedOrder;
  }

  /**
   * Update an existing order.
   *
   * @param orderId the order ID
   * @param orderDetails the updated order details
   * @return updated order
   * @throws ResourceNotFoundException if order not found
   */
  public Order updateOrder(Long orderId, Order orderDetails) {
    logger.info("Updating order with ID: {}", orderId);

    Order order = getOrderById(orderId);

    if (orderDetails.getOrderNumber() != null) {
      order.setOrderNumber(orderDetails.getOrderNumber());
    }
    if (orderDetails.getTotalAmount() != null) {
      order.setTotalAmount(orderDetails.getTotalAmount());
    }
    if (orderDetails.getStatus() != null) {
      order.setStatus(orderDetails.getStatus());
    }
    if (orderDetails.getDescription() != null) {
      order.setDescription(orderDetails.getDescription());
    }
    if (orderDetails.getDeliveryDate() != null) {
      order.setDeliveryDate(orderDetails.getDeliveryDate());
    }

    order.setUpdatedAt(LocalDateTime.now());
    Order updatedOrder = orderRepository.save(order);
    logger.info("Order updated successfully with ID: {}", orderId);
    return updatedOrder;
  }

  /**
   * Delete an order.
   *
   * @param orderId the order ID
   * @throws ResourceNotFoundException if order not found
   */
  public void deleteOrder(Long orderId) {
    logger.info("Deleting order with ID: {}", orderId);

    Order order = getOrderById(orderId);
    orderRepository.delete(order);
    logger.info("Order deleted successfully with ID: {}", orderId);
  }

  /**
   * Get orders by user ID.
   *
   * @param userId the user ID
   * @return list of orders for the user
   */
  public List<Order> getOrdersByUserId(Long userId) {
    logger.debug("Fetching orders for user ID: {}", userId);
    userRepository.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "User not found with ID: " + userId));
    return orderRepository.findByUserId(userId);
  }

  /**
   * Get orders by status.
   *
   * @param status the order status
   * @return list of orders with the specified status
   */
  public List<Order> getOrdersByStatus(String status) {
    logger.debug("Fetching orders with status: {}", status);
    return orderRepository.findByStatus(status);
  }

  /**
   * Get order by order number.
   *
   * @param orderNumber the order number
   * @return Order if found
   * @throws ResourceNotFoundException if order not found
   */
  public Order getOrderByOrderNumber(String orderNumber) {
    logger.debug("Fetching order with order number: {}", orderNumber);
    return orderRepository.findByOrderNumber(orderNumber)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Order not found with order number: " + orderNumber));
  }
}
