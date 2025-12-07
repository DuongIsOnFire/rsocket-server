package org.example.server.controller;

import org.example.server.repository.ClientRepository;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.messaging.rsocket.annotation.ConnectMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ConnectionController {

    private final ClientRepository repo;

    public ConnectionController(ClientRepository repo) {
        this.repo = repo;
    }

    @ConnectMapping("connect")
    public void onConnect(RSocketRequester requester, String clientId) {
        System.out.println("[Server] Client connected: " + clientId);

        // Lưu lại requester
        repo.addClient(clientId, requester);
    }
}