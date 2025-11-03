# Fuse 6 Enterprise Integration Demo

Comprehensive Fuse 6.2.1 application demonstrating multiple Camel 2 integration patterns for migration testing to Red Hat build of Apache Camel 4.10.

## Features

This demo application showcases:

### Camel Components
- **camel-core** & **camel-spring**: Core routing and Spring integration
- **camel-jackson**, **camel-jaxb**, **camel-csv**: Multiple data formats
- **camel-http4**, **camel-jetty9**: HTTP client and server
- **camel-jms** & **ActiveMQ**: Messaging integration
- **camel-sql**, **camel-jdbc**: Database integration
- **camel-ftp**: File transfer protocol
- **camel-quartz2**: Scheduled tasks
- **camel-velocity**: Templating
- **camel-metrics**: Performance monitoring
- **camel-cxf**: Web services

### Integration Patterns
1. **JMS/ActiveMQ Processing** (camel-context.xml)
   - Currency routing with content-based routing
   - JSON marshalling/unmarshalling
   - Topic publishing

2. **File Processing** (file-routes.xml)
   - CSV and JSON file processing
   - File splitting and aggregation
   - FTP integration
   - File to JMS bridge

3. **REST APIs** (rest-routes.xml)
   - Jetty-based REST endpoints
   - HTTP4 external API calls
   - Customer and Order APIs

4. **Database Integration** (database-routes.xml)
   - H2 in-memory database
   - Polling database for pending records
   - JMS to Database bridge
   - Database to JMS bridge

5. **Scheduled Tasks** (scheduled-routes.xml)
   - Quartz2-based scheduling
   - Report generation
   - Health checks
   - Metrics collection

### Processors
- **CurrencyParser**: Parses currency data from pipe-delimited format
- **OrderValidatorProcessor**: Validates orders using Camel 2 Exchange API (getIn/getOut)
- **DataEnricherProcessor**: Enriches messages with additional data
- **ErrorHandlerProcessor**: Handles errors and creates error responses
- **MessageTransformerProcessor**: Transforms message formats

### Service Beans
- **OrderService**: Order processing business logic
- **CustomerService**: Customer data retrieval

## Technologies

- **Fuse 6.2.1** (JBoss Fuse BOM)
- **Apache Camel 2.15.1**
- **ActiveMQ 5.11.0**
- **Spring Framework**
- **H2 Database**
- **Jackson JSON**
- **Java 7**

## Project Structure

```
sample-fuse6-app/
├── pom.xml                                    # Comprehensive POM with 20+ components
├── README.md
├── src/
│   └── main/
│       ├── java/mx/redhat/fuse/demo/
│       │   ├── CurrencyParser.java           # Currency parser processor
│       │   ├── processor/
│       │   │   ├── OrderValidatorProcessor.java      # Camel 2 getIn/getOut
│       │   │   ├── DataEnricherProcessor.java
│       │   │   ├── ErrorHandlerProcessor.java
│       │   │   └── MessageTransformerProcessor.java
│       │   └── service/
│       │       ├── OrderService.java
│       │       └── CustomerService.java
│       └── resources/
│           ├── META-INF/spring/
│           │   ├── camel-context.xml         # Main context (4.6KB)
│           │   ├── jms-routes.xml            # JMS routes (3.2KB, 3 routes)
│           │   ├── file-routes.xml           # File routes (2.8KB, 4 routes)
│           │   ├── rest-routes.xml           # REST routes (4.1KB, 3 routes)
│           │   ├── database-routes.xml       # DB routes (4.1KB, 4 routes)
│           │   └── scheduled-routes.xml      # Scheduled (2.6KB, 4 routes)
│           ├── application.properties
│           └── log4j.properties
```

### Architecture Pattern

This application uses the **modular routeContext pattern** - a best practice for large Fuse 6 applications:

- **ONE CamelContext** defined in `camel-context.xml`
- **Infrastructure beans** (ActiveMQ, Database, Processors) in main context
- **Routes organized** into separate `<routeContext>` files by domain
- **Referenced via** `<routeContextRef>` in main context
- **AI-friendly sizes**: Each file is 2.6-4.6KB (small context window)
- **Modular**: Average 3.6 routes per file for easy maintenance

This pattern:
✅ Maintains single CamelContext (proper Fuse 6 pattern)
✅ Enables modularity (routes by domain)
✅ Manages AI context window (small files)
✅ Follows enterprise best practices

## Building and Running

```bash
# Build the project
mvn clean install

# Run with Camel Maven Plugin
mvn camel:run
```

## Migration Target

This application is designed to be migrated to:
- **Red Hat build of Apache Camel 4.10.3.redhat-00019**
- **Spring Boot 3.x**
- **Java 21**

## Migration Challenges

This application demonstrates common Camel 2 patterns that need to be updated for Camel 4:

1. **Exchange API Changes**: `getIn()/getOut()` → `getMessage()`
2. **Component URI Changes**: `http4:` → `http:`, `jetty9:` → `jetty:`
3. **Dependency Updates**: Multiple component starters needed
4. **OSGi to Spring Boot**: Bundle packaging → JAR packaging
5. **XML DSL to Java DSL**: Spring XML routes → RouteBuilder classes
6. **Java Version**: Java 7 → Java 21
7. **Deprecated Components**: camel-xmljson, camel-quartz2
8. **Import Package Changes**: org.apache.camel.impl.* → org.apache.camel.support.*

## License

Apache License, Version 2.0
