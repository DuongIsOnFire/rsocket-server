package org.example.server.service;

import org.example.server.repository.ClientRepository;
import org.springframework.stereotype.Service;

@Service
public class NotifyService {

    private final ClientRepository repo;

    public NotifyService(ClientRepository repo) {
        this.repo = repo;
    }

    public void sendToClient(String clientId, String message) {
        var requester = repo.getClient(clientId);

        if (requester != null) {
            requester
                    .route("server-message")
                    .data(message)
                    .send()
                    .subscribe();

            System.out.println("[Server] Sent to client " + clientId + ": " + message);
        } else {
            System.out.println("[Server] No such client connected: " + clientId);
        }
    }
}