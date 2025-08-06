package com.excelr.fooddeliveryapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder; // Added Builder for consistency
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal; // Use BigDecimal for currency
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder // For easy object creation
public class OrderResponseDTO {
    private Long orderId; // Changed from 'id' to 'orderId' for consistency
    private Long userId;
    private Long restaurantId;
    private String restaurantName;
    private String deliveryAddress; // Full delivery address string
    private String orderStatus; // This will now correctly receive the enum name string
    private LocalDateTime orderDate; // Ensure this is LocalDateTime
    private Double totalAmount; // Using Double for totalAmount in DTO to match frontend expectation
    private String paymentMethod;
    private Boolean noContactDelivery;
    private String couponCode;
    private List<OrderItemDTO> orderItems; // List of items in the order
}