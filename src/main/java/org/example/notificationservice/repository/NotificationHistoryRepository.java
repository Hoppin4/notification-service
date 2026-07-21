package org.example.notificationservice.repository;

import org.example.notificationservice.entity.Customer;
import org.example.notificationservice.entity.NotificationHistory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NotificationHistoryRepository extends JpaRepository<NotificationHistory, UUID> {
    List<NotificationHistory> findByCustomer(Customer customer, Pageable pageable);
}
