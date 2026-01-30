package gr.evka.intelligent_logistics_api.dto;

import gr.evka.intelligent_logistics_api.enums.OrderStatus;

public record CreateOrderResponse(
        Long id,
        OrderStatus status
) {}
