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

import com.devops.businessapi.model.Transaction;
import com.devops.businessapi.service.TransactionService;

/**
 * REST Controller for Transaction entity.
 * Provides endpoints for transaction management operations.
 */
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

  private static final Logger logger = LoggerFactory.getLogger(TransactionController.class);

  private final TransactionService transactionService;

  public TransactionController(TransactionService transactionService) {
    this.transactionService = transactionService;
  }

  /**
   * Get all transactions.
   *
   * @return List of all transactions
   */
  @GetMapping
  public ResponseEntity<List<Transaction>> getAllTransactions() {
    logger.info("GET /api/transactions - Fetching all transactions");
    List<Transaction> transactions = transactionService.getAllTransactions();
    return ResponseEntity.ok(transactions);
  }

  /**
   * Get transaction by ID.
   *
   * @param transactionId the transaction ID
   * @return Transaction object
   */
  @GetMapping("/{transactionId}")
  public ResponseEntity<Transaction> getTransactionById(@PathVariable Long transactionId) {
    logger.info("GET /api/transactions/{} - Fetching transaction by ID", transactionId);
    Transaction transaction = transactionService.getTransactionById(transactionId);
    return ResponseEntity.ok(transaction);
  }

  /**
   * Create a new transaction.
   *
   * @param transaction the transaction object to create
   * @return Created transaction object
   */
  @PostMapping
  public ResponseEntity<Transaction> createTransaction(
      @Valid @RequestBody Transaction transaction) {
    logger.info("POST /api/transactions - Creating new transaction for order ID: {}",
        transaction.getOrder().getOrderId());
    Transaction createdTransaction = transactionService.createTransaction(transaction);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdTransaction);
  }

  /**
   * Update transaction by ID.
   *
   * @param transactionId the transaction ID
   * @param transactionDetails the updated transaction details
   * @return Updated transaction object
   */
  @PutMapping("/{transactionId}")
  public ResponseEntity<Transaction> updateTransaction(
      @PathVariable Long transactionId, @Valid @RequestBody Transaction transactionDetails) {
    logger.info("PUT /api/transactions/{} - Updating transaction", transactionId);
    Transaction updatedTransaction = transactionService.updateTransaction(
        transactionId, transactionDetails);
    return ResponseEntity.ok(updatedTransaction);
  }

  /**
   * Delete transaction by ID.
   *
   * @param transactionId the transaction ID
   * @return No content response
   */
  @DeleteMapping("/{transactionId}")
  public ResponseEntity<Void> deleteTransaction(@PathVariable Long transactionId) {
    logger.info("DELETE /api/transactions/{} - Deleting transaction", transactionId);
    transactionService.deleteTransaction(transactionId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Get transactions by order ID.
   *
   * @param orderId the order ID
   * @return List of transactions for the order
   */
  @GetMapping("/order/{orderId}")
  public ResponseEntity<List<Transaction>> getTransactionsByOrderId(
      @PathVariable Long orderId) {
    logger.info("GET /api/transactions/order/{} - Fetching transactions for order",
        orderId);
    List<Transaction> transactions = transactionService.getTransactionsByOrderId(orderId);
    return ResponseEntity.ok(transactions);
  }

  /**
   * Get transactions by status.
   *
   * @param status the transaction status
   * @return List of transactions with the specified status
   */
  @GetMapping("/status/{status}")
  public ResponseEntity<List<Transaction>> getTransactionsByStatus(
      @PathVariable String status) {
    logger.info("GET /api/transactions/status/{} - Fetching transactions by status",
        status);
    List<Transaction> transactions = transactionService.getTransactionsByStatus(status);
    return ResponseEntity.ok(transactions);
  }

  /**
   * Get transactions by type.
   *
   * @param type the transaction type
   * @return List of transactions with the specified type
   */
  @GetMapping("/type/{type}")
  public ResponseEntity<List<Transaction>> getTransactionsByType(@PathVariable String type) {
    logger.info("GET /api/transactions/type/{} - Fetching transactions by type", type);
    List<Transaction> transactions = transactionService.getTransactionsByType(type);
    return ResponseEntity.ok(transactions);
  }

  /**
   * Get transaction by transaction number.
   *
   * @param transactionNumber the transaction number
   * @return Transaction object
   */
  @GetMapping("/number")
  public ResponseEntity<Transaction> getTransactionByTransactionNumber(
      @RequestParam String transactionNumber) {
    logger.info(
        "GET /api/transactions/number?transactionNumber={} - Fetching transaction by number",
        transactionNumber);
    Transaction transaction = transactionService.getTransactionByTransactionNumber(
        transactionNumber);
    return ResponseEntity.ok(transaction);
  }
}
