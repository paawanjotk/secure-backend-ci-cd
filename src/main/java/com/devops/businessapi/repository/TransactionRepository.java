package com.devops.businessapi.repository;

import com.devops.businessapi.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Transaction entity.
 * Provides database access operations for transactions.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

  /**
   * Find transactions by order ID.
   *
   * @param orderId the order's ID
   * @return list of transactions for the order
   */
  @Query("SELECT t FROM Transaction t WHERE t.order.orderId = :orderId")
  List<Transaction> findByOrderId(@Param("orderId") Long orderId);

  /**
   * Find a transaction by transaction number.
   *
   * @param transactionNumber the transaction number
   * @return Optional containing the transaction if found
   */
  Optional<Transaction> findByTransactionNumber(String transactionNumber);

  /**
   * Find transactions by status.
   *
   * @param status the transaction status
   * @return list of transactions with the specified status
   */
  @Query("SELECT t FROM Transaction t WHERE t.status = :status")
  List<Transaction> findByStatus(@Param("status") String status);

  /**
   * Find transactions by type.
   *
   * @param type the transaction type
   * @return list of transactions with the specified type
   */
  @Query("SELECT t FROM Transaction t WHERE t.type = :type")
  List<Transaction> findByType(@Param("type") String type);

  /**
   * Check if transaction exists by transaction number.
   *
   * @param transactionNumber the transaction number
   * @return true if transaction exists, false otherwise
   */
  boolean existsByTransactionNumber(String transactionNumber);
}
