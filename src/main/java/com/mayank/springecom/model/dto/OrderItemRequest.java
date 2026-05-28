package com.mayank.springecom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}