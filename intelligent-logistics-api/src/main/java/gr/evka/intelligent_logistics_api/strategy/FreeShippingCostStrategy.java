package gr.evka.intelligent_logistics_api.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("FREE")
public class FreeShippingCostStrategy implements ShippingCostStrategy {

    @Override
    public BigDecimal calculateCost(double weight) {
        return BigDecimal.ZERO;
    }
}
