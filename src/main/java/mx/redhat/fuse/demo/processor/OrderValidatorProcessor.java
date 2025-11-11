package mx.redhat.fuse.demo.processor;

import java.util.Map;
import java.util.Set;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Java EE Bean Validation (javax.* -> will migrate to jakarta.validation.*)
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Validates order messages using Camel 2 Exchange API
 * Demonstrates getIn(), getOut(), and header manipulation
 */
public class OrderValidatorProcessor implements Processor {

    private static final Logger LOG = LoggerFactory.getLogger(OrderValidatorProcessor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        // Get input message body using Camel 2 API
        String orderData = exchange.getIn().getBody(String.class);

        LOG.info("Validating order: {}", orderData);

        // Extract headers using getIn()
        String orderId = exchange.getIn().getHeader("orderId", String.class);
        String customerId = exchange.getIn().getHeader("customerId", String.class);

        // Validate order
        boolean isValid = validateOrder(orderData, orderId, customerId);

        if (!isValid) {
            LOG.error("Order validation failed for orderId: {}", orderId);
            exchange.getIn().setHeader("validationStatus", "FAILED");
            exchange.getIn().setHeader("errorMessage", "Invalid order data");
            throw new IllegalArgumentException("Order validation failed");
        }

        // Set output message using getOut() - Camel 2 style
        exchange.getOut().setBody(orderData);
        exchange.getOut().setHeader("validationStatus", "SUCCESS");
        exchange.getOut().setHeader("validatedAt", System.currentTimeMillis());

        // Copy all input headers to output
        exchange.getOut().setHeaders(exchange.getIn().getHeaders());

        LOG.info("Order validation successful for orderId: {}", orderId);
    }

    private boolean validateOrder(String orderData, String orderId, String customerId) {
        if (orderData == null || orderData.isEmpty()) {
            return false;
        }
        if (orderId == null || orderId.isEmpty()) {
            return false;
        }
        if (customerId == null || customerId.isEmpty()) {
            return false;
        }
        return true;
    }
}
