# Simple Apache Camel Route Project

A basic Apache Camel route project demonstrating message routing and transformation.

## Project Structure

```
simple-camel-route/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/example/camel/
    │   │       ├── SimpleCamelRouteApp.java   (Main application)
    │   │       └── SimpleRoute.java           (Route definitions)
    │   └── resources/
    │       └── log4j.xml                      (Logging configuration)
    └── test/
```

## Features

- **Timer Route**: Automatically sends messages every 5 seconds
- **Direct Route**: Processes input messages with transformation
- **Logging**: Logs all message flow
- **Simple Transformation**: Converts incoming messages

## How to Build

```bash
mvn clean install
```

## How to Run

```bash
mvn exec:java -Dexec.mainClass="com.example.camel.SimpleCamelRouteApp"
```

Or run the compiled JAR:

```bash
java -jar target/simple-camel-route-1.0.0.jar
```

## Route Overview

1. **Timer Route**: Sends a timestamped message every 5 seconds
2. **Input Route**: Receives messages and logs them
3. **Transformation**: Prefixes received messages with "Hello from Camel!"
4. **Output**: Logs the transformed message

## Dependencies

- Apache Camel 3.20.0
- Java 11+
- Log4j 2.20.0

## Expected Output

```
Timer route: Message from timer at 2025-12-15 14:30:45
Received message: Message from timer at 2025-12-15 14:30:45
Transformed message: Hello from Camel! Message from timer at 2025-12-15 14:30:45
```

## Next Steps

Customize the route by:
- Modifying `SimpleRoute.java` to add new endpoints
- Adding file processing capabilities
- Integrating with databases or message brokers
- Creating custom processors
