package com.example.camel;

import org.apache.camel.builder.RouteBuilder;

/**
 * Simple Camel route that demonstrates basic message routing.
 * This route:
 * 1. Reads messages from a direct:input endpoint
 * 2. Logs the incoming message
 * 3. Transforms the message
 * 4. Logs the transformed message
 */
public class SimpleRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        
        // Simple route: Direct input -> Log -> Output
        from("direct:input")
            .log(">>> [RECEIVED] ${body}")
            .transform().simple("Hello from Camel! ${body}")
            .log(">>> [TRANSFORMED] ${body}")
            .to("direct:output");

        // Timer-based route that triggers every 5 seconds
        from("timer:simpleTimer?period=5000")
            .setBody(simple("Message from timer at ${date:now:yyyy-MM-dd HH:mm:ss}"))
            .log(">>> [TIMER] ${body}")
            .to("direct:input");
    }
}
