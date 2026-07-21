package org.example.notificationservice.service;


import org.example.notificationservice.dto.NotificationHistoryRequest;
import org.example.notificationservice.dto.NotificationHistoryResponse;
import org.example.notificationservice.entity.Customer;
import org.example.notificationservice.entity.NotificationHistory;
import org.example.notificationservice.repository.CustomerRepository;
import org.example.notificationservice.repository.NotificationHistoryRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class NotificationHistoryService {
    private final NotificationHistoryRepository notificationHistoryRepository;
    private final CustomerRepository customerRepository;
    private final ObjectMapper objectMapper;

    public NotificationHistoryService(NotificationHistoryRepository notificationHistoryRepository, CustomerRepository customerRepository, ObjectMapper objectMapper) {
        this.notificationHistoryRepository = notificationHistoryRepository;
        this.customerRepository = customerRepository;
        this.objectMapper = objectMapper;
    }


    public List<NotificationHistoryResponse> getHistory(NotificationHistoryRequest request){
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Pageable pageable = PageRequest.of(
                request.getPage(),
                20,
                Sort.by(Sort.Direction.DESC, "createdAt")
        );

        List<NotificationHistory> history = notificationHistoryRepository.findByCustomer(customer, pageable);
        return history.stream()
                .map(h -> {
                    NotificationHistoryResponse response =
                            objectMapper.convertValue(h, NotificationHistoryResponse.class);

                    response.setNotificationId(h.getNotification().getId());
                    response.setCustomerId(h.getCustomer().getId());

                    return response;
                })
                .toList();
    }
}
