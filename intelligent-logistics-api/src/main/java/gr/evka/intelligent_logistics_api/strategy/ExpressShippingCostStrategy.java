package gr.evka.intelligent_logistics_api.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("EXPRESS")
public class ExpressShippingCostStrategy implements ShippingCostStrategy {

    @Override
    public BigDecimal calculateCost(double weight) {
        double base = weight * 2.5;
        return BigDecimal.valueOf(base * 1.5); // +50%
    }
}
