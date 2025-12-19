package com.ejemplo.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ConsumerRoute extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        from("rabbitmq:test.camel.queue"
                + "?hostname=localhost"
                + "&username=guest&password=guest"
                + "&exchangeType=direct"
                + "&routingKey=test.camel.queue"
                + "&queue=test.camel.queue"
                + "&declare=true"
                + "&durable=true"
                + "&autoDelete=false")
            .log("Mensaje recibido: ${body}");
    }
}
