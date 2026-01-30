package gr.evka.intelligent_logistics_api.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("STANDARD")
public class StandardShippingCostStrategy implements ShippingCostStrategy {

    @Override
    public BigDecimal calculateCost(double weight) {
        return BigDecimal.valueOf(weight * 2.5);
    }
}
