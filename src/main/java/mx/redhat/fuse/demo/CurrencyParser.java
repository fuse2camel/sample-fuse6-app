package mx.redhat.fuse.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
// Old Camel 2 imports that moved in Camel 4 (will migrate to org.apache.camel.support.*)
import org.apache.camel.impl.DefaultExchange;
import org.apache.camel.impl.DefaultMessage;

public class CurrencyParser implements Processor{

	@Override
	public void process(Exchange exchange) throws Exception {
		// Camel 2 API: getIn() - will migrate to getMessage() in Camel 4
		String payload = exchange.getIn().getBody(String.class);
		// do something with the payload and/or exchange here

		Map<String, String> map = new HashMap<String, String>();

		StringTokenizer st = new StringTokenizer(payload, "|");

		String token;
		String[] decomposedToken;

		while (st.hasMoreTokens()) {
			token = st.nextToken();
			decomposedToken = token.split(":");
			map.put(decomposedToken[0], decomposedToken[1]);
		}

		// Copy headers from input to output (Camel 2 pattern)
		String sourceSystem = exchange.getIn().getHeader("SourceSystem", String.class);
		if (sourceSystem != null) {
			exchange.getOut().setHeader("SourceSystem", sourceSystem);
		}

		// Camel 2 API: getOut() - will migrate to getMessage() in Camel 4
		exchange.getOut().setBody(map);
	}

	/**
	 * Helper method to enrich exchange with metadata (uses Camel 2 APIs)
	 */
	public void enrichExchangeMetadata(Exchange exchange, String metadataKey, String metadataValue) {
		// Camel 2 pattern: setting headers on getOut()
		exchange.getOut().setHeader(metadataKey, metadataValue);
		// Preserve existing body from input
		exchange.getOut().setBody(exchange.getIn().getBody());
	}

}
