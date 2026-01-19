package com.devops.businessapi.repository;

import com.devops.businessapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * Repository interface for User entity.
 * Provides database access operations for users.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  /**
   * Find a user by email.
   *
   * @param email the user's email
   * @return Optional containing the user if found
   */
  Optional<User> findByEmail(String email);

  /**
   * Find all active users.
   *
   * @return list of active users
   */
  @Query("SELECT u FROM User u WHERE u.active = true")
  List<User> findAllActiveUsers();

  /**
   * Find users by city.
   *
   * @param city the city name
   * @return list of users in the specified city
   */
  @Query("SELECT u FROM User u WHERE u.city = :city")
  List<User> findByCity(@Param("city") String city);

  /**
   * Find users by state.
   *
   * @param state the state name
   * @return list of users in the specified state
   */
  @Query("SELECT u FROM User u WHERE u.state = :state")
  List<User> findByState(@Param("state") String state);

  /**
   * Check if user exists by email.
   *
   * @param email the email to check
   * @return true if user exists, false otherwise
   */
  boolean existsByEmail(String email);
}
