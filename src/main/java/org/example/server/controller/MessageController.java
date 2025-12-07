package org.example.server.controller;

import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
@AllArgsConstructor
public class MessageController {

    @MessageMapping("ping")
    public Mono<String> handleMessage(String msg) {
        System.out.println("[Server] Received: " + msg);
        return Mono.just("Server received: " + msg);
    }


    @MessageMapping("client-message")
    public void handleClientMessage(String msg) {
        System.out.println("[Server] Received from client: " + msg);
    }
}
