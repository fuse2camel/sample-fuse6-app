package mx.redhat.fuse.demo.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Transforms message format from CSV to custom format
 * Demonstrates Camel 2 message transformation
 */
public class MessageTransformerProcessor implements Processor {

    private static final Logger LOG = LoggerFactory.getLogger(MessageTransformerProcessor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        String input = exchange.getIn().getBody(String.class);

        LOG.debug("Transforming message: {}", input);

        // Transform CSV to pipe-delimited
        String transformed = transformMessage(input);

        // Set transformed output using Camel 2 API
        exchange.getOut().setBody(transformed);
        exchange.getOut().setHeader("transformedAt", System.currentTimeMillis());
        exchange.getOut().setHeader("transformationType", "CSV_TO_PIPE");

        // Copy headers from input
        exchange.getOut().setHeaders(exchange.getIn().getHeaders());

        LOG.info("Message transformation completed");
    }

    private String transformMessage(String csvData) {
        if (csvData == null || csvData.isEmpty()) {
            return "";
        }

        // Simple CSV to pipe transformation
        return csvData.replace(",", "|");
    }
}
