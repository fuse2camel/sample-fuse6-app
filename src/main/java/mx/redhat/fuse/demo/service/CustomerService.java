package mx.redhat.fuse.demo.service;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Customer service for retrieving customer information
 */
public class CustomerService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerService.class);

    public Map<String, Object> getCustomerById(String customerId) {
        LOG.info("Looking up customer: {}", customerId);

        Map<String, Object> customer = new HashMap<String, Object>();
        customer.put("customerId", customerId);
        customer.put("customerName", "Customer " + customerId);
        customer.put("tier", "GOLD");
        customer.put("active", true);

        return customer;
    }

    public String getCustomerTier(String customerId) {
        return "GOLD";
    }
}
