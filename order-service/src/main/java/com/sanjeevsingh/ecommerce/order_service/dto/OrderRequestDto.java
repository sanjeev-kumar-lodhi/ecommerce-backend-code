package com.sanjeevsingh.ecommerce.order_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {
    private Long id;
    private Double totalPrice;
    private List<OrderRequestItemDto> items;
}
