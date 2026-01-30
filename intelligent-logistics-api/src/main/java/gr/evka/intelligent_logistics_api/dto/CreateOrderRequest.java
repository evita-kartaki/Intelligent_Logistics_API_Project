package gr.evka.intelligent_logistics_api.dto;

import gr.evka.intelligent_logistics_api.enums.ShippingType;

public record CreateOrderRequest(
        String customerName,
        double weight,
        String destination,
        ShippingType shippingType
) {}
