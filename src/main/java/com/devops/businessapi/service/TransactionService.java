package com.devops.businessapi.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devops.businessapi.exception.ResourceNotFoundException;
import com.devops.businessapi.model.Order;
import com.devops.businessapi.model.Transaction;
import com.devops.businessapi.repository.OrderRepository;
import com.devops.businessapi.repository.TransactionRepository;

/**
 * Service class for Transaction entity.
 * Contains business logic for transaction operations.
 */
@Service
@Transactional
public class TransactionService {

  private static final Logger logger = LoggerFactory.getLogger(TransactionService.class);

  private final TransactionRepository transactionRepository;
  private final OrderRepository orderRepository;

  public TransactionService(TransactionRepository transactionRepository,
      OrderRepository orderRepository) {
    this.transactionRepository = transactionRepository;
    this.orderRepository = orderRepository;
  }

  /**
   * Get all transactions.
   *
   * @return list of all transactions
   */
  public List<Transaction> getAllTransactions() {
    logger.debug("Fetching all transactions");
    return transactionRepository.findAll();
  }

  /**
   * Get transaction by ID.
   *
   * @param transactionId the transaction ID
   * @return Transaction if found
   * @throws ResourceNotFoundException if transaction not found
   */
  public Transaction getTransactionById(Long transactionId) {
    logger.debug("Fetching transaction with ID: {}", transactionId);
    return transactionRepository.findById(transactionId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Transaction not found with ID: " + transactionId));
  }

  /**
   * Create a new transaction.
   *
   * @param transaction the transaction to create
   * @return created transaction
   * @throws ResourceNotFoundException if order not found
   */
  public Transaction createTransaction(Transaction transaction) {
    logger.info("Creating new transaction for order ID: {}",
        transaction.getOrder().getOrderId());

    Order order = orderRepository.findById(transaction.getOrder().getOrderId())
        .orElseThrow(() -> new ResourceNotFoundException(
            "Order not found with ID: " + transaction.getOrder().getOrderId()));

    transaction.setOrder(order);
    transaction.setCreatedAt(LocalDateTime.now());
    transaction.setUpdatedAt(LocalDateTime.now());
    if (transaction.getStatus() == null) {
      transaction.setStatus("PENDING");
    }

    Transaction savedTransaction = transactionRepository.save(transaction);
    logger.info("Transaction created successfully with ID: {}",
        savedTransaction.getTransactionId());
    return savedTransaction;
  }

  /**
   * Update an existing transaction.
   *
   * @param transactionId the transaction ID
   * @param transactionDetails the updated transaction details
   * @return updated transaction
   * @throws ResourceNotFoundException if transaction not found
   */
  public Transaction updateTransaction(Long transactionId,
      Transaction transactionDetails) {
    logger.info("Updating transaction with ID: {}", transactionId);

    Transaction transaction = getTransactionById(transactionId);

    if (transactionDetails.getTransactionNumber() != null) {
      transaction.setTransactionNumber(transactionDetails.getTransactionNumber());
    }
    if (transactionDetails.getAmount() != null) {
      transaction.setAmount(transactionDetails.getAmount());
    }
    if (transactionDetails.getType() != null) {
      transaction.setType(transactionDetails.getType());
    }
    if (transactionDetails.getStatus() != null) {
      transaction.setStatus(transactionDetails.getStatus());
    }
    if (transactionDetails.getPaymentMethod() != null) {
      transaction.setPaymentMethod(transactionDetails.getPaymentMethod());
    }
    if (transactionDetails.getReferenceNumber() != null) {
      transaction.setReferenceNumber(transactionDetails.getReferenceNumber());
    }

    transaction.setUpdatedAt(LocalDateTime.now());
    Transaction updatedTransaction = transactionRepository.save(transaction);
    logger.info("Transaction updated successfully with ID: {}", transactionId);
    return updatedTransaction;
  }

  /**
   * Delete a transaction.
   *
   * @param transactionId the transaction ID
   * @throws ResourceNotFoundException if transaction not found
   */
  public void deleteTransaction(Long transactionId) {
    logger.info("Deleting transaction with ID: {}", transactionId);

    Transaction transaction = getTransactionById(transactionId);
    transactionRepository.delete(transaction);
    logger.info("Transaction deleted successfully with ID: {}", transactionId);
  }

  /**
   * Get transactions by order ID.
   *
   * @param orderId the order ID
   * @return list of transactions for the order
   */
  public List<Transaction> getTransactionsByOrderId(Long orderId) {
    logger.debug("Fetching transactions for order ID: {}", orderId);
    orderRepository.findById(orderId)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Order not found with ID: " + orderId));
    return transactionRepository.findByOrderId(orderId);
  }

  /**
   * Get transactions by status.
   *
   * @param status the transaction status
   * @return list of transactions with the specified status
   */
  public List<Transaction> getTransactionsByStatus(String status) {
    logger.debug("Fetching transactions with status: {}", status);
    return transactionRepository.findByStatus(status);
  }

  /**
   * Get transactions by type.
   *
   * @param type the transaction type
   * @return list of transactions with the specified type
   */
  public List<Transaction> getTransactionsByType(String type) {
    logger.debug("Fetching transactions with type: {}", type);
    return transactionRepository.findByType(type);
  }

  /**
   * Get transaction by transaction number.
   *
   * @param transactionNumber the transaction number
   * @return Transaction if found
   * @throws ResourceNotFoundException if transaction not found
   */
  public Transaction getTransactionByTransactionNumber(String transactionNumber) {
    logger.debug("Fetching transaction with number: {}", transactionNumber);
    return transactionRepository.findByTransactionNumber(transactionNumber)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Transaction not found with number: " + transactionNumber));
  }
}
