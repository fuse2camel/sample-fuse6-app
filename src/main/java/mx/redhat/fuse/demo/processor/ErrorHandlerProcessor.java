package mx.redhat.fuse.demo.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Handles errors and formats error responses
 * Demonstrates Camel 2 error handling patterns
 */
public class ErrorHandlerProcessor implements Processor {

    private static final Logger LOG = LoggerFactory.getLogger(ErrorHandlerProcessor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        // Get exception from exchange
        Exception exception = exchange.getProperty(Exchange.EXCEPTION_CAUGHT, Exception.class);

        if (exception == null) {
            LOG.warn("ErrorHandlerProcessor called but no exception found");
            return;
        }

        LOG.error("Processing error: {}", exception.getMessage(), exception);

        // Extract original message
        String originalBody = exchange.getIn().getBody(String.class);

        // Create error response
        StringBuilder errorResponse = new StringBuilder();
        errorResponse.append("ERROR: ").append(exception.getMessage()).append("\n");
        errorResponse.append("Error Type: ").append(exception.getClass().getSimpleName()).append("\n");
        errorResponse.append("Original Message: ").append(originalBody).append("\n");
        errorResponse.append("Timestamp: ").append(System.currentTimeMillis()).append("\n");

        // Set error response as output
        exchange.getOut().setBody(errorResponse.toString());
        exchange.getOut().setHeader("errorHandled", true);
        exchange.getOut().setHeader("errorType", exception.getClass().getSimpleName());
        exchange.getOut().setHeader(Exchange.HTTP_RESPONSE_CODE, 500);

        // Mark exception as handled
        exchange.setProperty(Exchange.EXCEPTION_HANDLED, true);

        LOG.info("Error handled and response created");
    }
}
