package gr.evka.intelligent_logistics_api.controller;

import gr.evka.intelligent_logistics_api.entity.Order;
import gr.evka.intelligent_logistics_api.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping
    public Map<String, Object> getAnalytics() {
        Map<String, Object> result = new HashMap<>();

        BigDecimal totalRevenue = analyticsService.getTotalRevenue();
        Map<String, List<Order>> grouped = analyticsService.getOrdersGroupedByDestination();
        Optional<Order> mostExpensive = analyticsService.getMostExpensiveOrder();
        List<Long> delayedIds = analyticsService.getDelayedOrderIds();

        result.put("totalRevenue", totalRevenue);
        result.put("groupedByDestination", grouped);
        result.put("mostExpensiveOrder", mostExpensive.orElse(null));
        result.put("delayedOrderIds", delayedIds);

        return result;
    }
}
