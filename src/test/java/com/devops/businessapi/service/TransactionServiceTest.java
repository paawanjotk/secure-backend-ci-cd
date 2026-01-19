package com.devops.businessapi.service;

import java.math.BigDecimal;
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
import com.devops.businessapi.model.Transaction;
import com.devops.businessapi.model.User;
import com.devops.businessapi.repository.OrderRepository;
import com.devops.businessapi.repository.TransactionRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for TransactionService.
 */
@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

  @Mock
  private TransactionRepository transactionRepository;

  @Mock
  private OrderRepository orderRepository;

  @InjectMocks
  private TransactionService transactionService;

  private Transaction testTransaction;
  private Order testOrder;
  private User testUser;

  @BeforeEach
  void setUp() {
    testUser = new User();
    testUser.setUserId(1L);

    testOrder = new Order();
    testOrder.setOrderId(1L);
    testOrder.setUser(testUser);

    testTransaction = new Transaction();
    testTransaction.setTransactionId(1L);
    testTransaction.setTransactionNumber("TXN-001");
    testTransaction.setOrder(testOrder);
    testTransaction.setAmount(new BigDecimal("100.00"));
    testTransaction.setStatus("COMPLETED");
    testTransaction.setType("PAYMENT");
  }

  @Test
  void testGetAllTransactions() {
    List<Transaction> transactions = List.of(testTransaction);
    when(transactionRepository.findAll()).thenReturn(transactions);

    List<Transaction> result = transactionService.getAllTransactions();

    assertEquals(1, result.size());
    assertEquals("TXN-001", result.get(0).getTransactionNumber());
    verify(transactionRepository, times(1)).findAll();
  }

  @Test
  void testGetTransactionById_Success() {
    when(transactionRepository.findById(1L)).thenReturn(Optional.of(testTransaction));

    Transaction result = transactionService.getTransactionById(1L);

    assertNotNull(result);
    assertEquals(1L, result.getTransactionId());
    assertEquals("TXN-001", result.getTransactionNumber());
    verify(transactionRepository, times(1)).findById(1L);
  }

  @Test
  void testGetTransactionById_NotFound() {
    when(transactionRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () ->
        transactionService.getTransactionById(999L));
    verify(transactionRepository, times(1)).findById(999L);
  }

  @Test
  void testCreateTransaction_Success() {
    Transaction newTransaction = new Transaction();
    newTransaction.setOrder(testOrder);
    newTransaction.setAmount(new BigDecimal("100.00"));
    newTransaction.setType("PAYMENT");

    Transaction savedTransaction = new Transaction();
    savedTransaction.setTransactionId(1L);
    savedTransaction.setOrder(testOrder);
    savedTransaction.setAmount(new BigDecimal("100.00"));
    savedTransaction.setType("PAYMENT");
    savedTransaction.setStatus("PENDING");

    when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
    when(transactionRepository.save(any(Transaction.class))).thenReturn(savedTransaction);

    Transaction result = transactionService.createTransaction(newTransaction);

    assertNotNull(result);
    assertEquals("PENDING", result.getStatus());
    verify(orderRepository, times(1)).findById(1L);
    verify(transactionRepository, times(1)).save(any(Transaction.class));
  }

  @Test
  void testCreateTransaction_OrderNotFound() {
    when(orderRepository.findById(anyLong())).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () ->
        transactionService.createTransaction(testTransaction));
    verify(transactionRepository, times(0)).save(any(Transaction.class));
  }

  @Test
  void testUpdateTransaction_Success() {
    Transaction updatedDetails = new Transaction();
    updatedDetails.setStatus("COMPLETED");

    when(transactionRepository.findById(1L)).thenReturn(Optional.of(testTransaction));
    when(transactionRepository.save(any(Transaction.class))).thenReturn(testTransaction);

    Transaction result = transactionService.updateTransaction(1L, updatedDetails);

    assertNotNull(result);
    verify(transactionRepository, times(1)).findById(1L);
    verify(transactionRepository, times(1)).save(any(Transaction.class));
  }

  @Test
  void testDeleteTransaction_Success() {
    when(transactionRepository.findById(1L)).thenReturn(Optional.of(testTransaction));

    transactionService.deleteTransaction(1L);

    verify(transactionRepository, times(1)).findById(1L);
    verify(transactionRepository, times(1)).delete(any(Transaction.class));
  }

  @Test
  void testGetTransactionsByOrderId_Success() {
    List<Transaction> transactions = List.of(testTransaction);
    when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
    when(transactionRepository.findByOrderId(1L)).thenReturn(transactions);

    List<Transaction> result = transactionService.getTransactionsByOrderId(1L);

    assertEquals(1, result.size());
    verify(transactionRepository, times(1)).findByOrderId(1L);
  }

  @Test
  void testGetTransactionsByStatus() {
    List<Transaction> transactions = List.of(testTransaction);
    when(transactionRepository.findByStatus("COMPLETED")).thenReturn(transactions);

    List<Transaction> result = transactionService.getTransactionsByStatus("COMPLETED");

    assertEquals(1, result.size());
    assertEquals("COMPLETED", result.get(0).getStatus());
    verify(transactionRepository, times(1)).findByStatus("COMPLETED");
  }

  @Test
  void testGetTransactionsByType() {
    List<Transaction> transactions = List.of(testTransaction);
    when(transactionRepository.findByType("PAYMENT")).thenReturn(transactions);

    List<Transaction> result = transactionService.getTransactionsByType("PAYMENT");

    assertEquals(1, result.size());
    assertEquals("PAYMENT", result.get(0).getType());
    verify(transactionRepository, times(1)).findByType("PAYMENT");
  }

  @Test
  void testGetTransactionByTransactionNumber_Success() {
    when(transactionRepository.findByTransactionNumber("TXN-001"))
        .thenReturn(Optional.of(testTransaction));

    Transaction result = transactionService.getTransactionByTransactionNumber("TXN-001");

    assertNotNull(result);
    assertEquals("TXN-001", result.getTransactionNumber());
    verify(transactionRepository, times(1)).findByTransactionNumber("TXN-001");
  }
}
