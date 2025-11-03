package mx.redhat.fuse.demo.service;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Order service for processing business logic
 * Demonstrates service bean pattern in Camel 2
 */
public class OrderService {

    private static final Logger LOG = LoggerFactory.getLogger(OrderService.class);

    public String processOrder(String orderData) {
        LOG.info("Processing order: {}", orderData);

        // Simulate order processing
        String processedOrder = "PROCESSED:" + orderData;

        LOG.debug("Order processed successfully");
        return processedOrder;
    }

    public Map<String, Object> enrichOrder(Map<String, Object> order) {
        LOG.info("Enriching order data");

        if (order == null) {
            order = new HashMap<String, Object>();
        }

        order.put("processedBy", "OrderService");
        order.put("status", "ENRICHED");

        return order;
    }

    public boolean validateOrderData(String orderData) {
        LOG.debug("Validating order data");
        return orderData != null && !orderData.isEmpty();
    }
}
