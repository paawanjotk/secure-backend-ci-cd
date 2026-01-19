package com.devops.businessapi.repository;

import com.devops.businessapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Order entity.
 * Provides database access operations for orders.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  /**
   * Find orders by user ID.
   *
   * @param userId the user's ID
   * @return list of orders for the user
   */
  @Query("SELECT o FROM Order o WHERE o.user.userId = :userId")
  List<Order> findByUserId(@Param("userId") Long userId);

  /**
   * Find an order by order number.
   *
   * @param orderNumber the order number
   * @return Optional containing the order if found
   */
  Optional<Order> findByOrderNumber(String orderNumber);

  /**
   * Find orders by status.
   *
   * @param status the order status
   * @return list of orders with the specified status
   */
  @Query("SELECT o FROM Order o WHERE o.status = :status")
  List<Order> findByStatus(@Param("status") String status);

  /**
   * Count orders by user ID.
   *
   * @param userId the user's ID
   * @return count of orders for the user
   */
  @Query("SELECT COUNT(o) FROM Order o WHERE o.user.userId = :userId")
  long countByUserId(@Param("userId") Long userId);

  /**
   * Check if order exists by order number.
   *
   * @param orderNumber the order number
   * @return true if order exists, false otherwise
   */
  boolean existsByOrderNumber(String orderNumber);
}
