package mx.redhat.fuse.demo.processor;

import java.util.HashMap;
import java.util.Map;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Java EE CDI annotations (javax.* -> will migrate to jakarta.inject.* and jakarta.annotation.*)
import javax.inject.Inject;
import javax.inject.Named;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

/**
 * Enriches message data with additional information
 * Demonstrates Camel 2 pattern for data enrichment
 */
public class DataEnricherProcessor implements Processor {

    private static final Logger LOG = LoggerFactory.getLogger(DataEnricherProcessor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        // Get message body
        @SuppressWarnings("unchecked")
        Map<String, Object> data = exchange.getIn().getBody(Map.class);

        if (data == null) {
            data = new HashMap<String, Object>();
        }

        LOG.debug("Enriching data: {}", data);

        // Enrich with additional fields
        data.put("enrichedAt", System.currentTimeMillis());
        data.put("processorName", this.getClass().getSimpleName());
        data.put("environment", "PRODUCTION");

        // Get customer ID from header
        String customerId = exchange.getIn().getHeader("customerId", String.class);
        if (customerId != null) {
            // Simulate customer data lookup
            Map<String, String> customerInfo = lookupCustomerInfo(customerId);
            data.put("customerInfo", customerInfo);
        }

        // Set enriched data back to exchange
        exchange.getIn().setBody(data);

        LOG.info("Data enrichment completed");
    }

    private Map<String, String> lookupCustomerInfo(String customerId) {
        // Simulate database/cache lookup
        Map<String, String> customerInfo = new HashMap<String, String>();
        customerInfo.put("customerId", customerId);
        customerInfo.put("customerName", "Customer " + customerId);
        customerInfo.put("tier", "GOLD");
        return customerInfo;
    }
}
