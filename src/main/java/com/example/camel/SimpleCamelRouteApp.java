package com.example.camel;

import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;

/**
 * A simple Apache Camel route application.
 * This route demonstrates a basic file processing workflow.
 */
public class SimpleCamelRouteApp {

    public static void main(String[] args) throws Exception {
        // Create a Camel context
        CamelContext camelContext = new DefaultCamelContext();

        // Add the route
        camelContext.addRoutes(new SimpleRoute());

        // Start the context
        camelContext.start();

        System.out.println("Camel route started successfully!");
        System.out.println("Route is running... Press Ctrl+C to stop.");

        // Keep the application running
        Thread.sleep(Long.MAX_VALUE);
    }
}
