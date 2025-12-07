package org.example.server.repository;

import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ClientRepository {
    private final Map<String, RSocketRequester> clients = new ConcurrentHashMap<>();

    public void addClient(String clientId, RSocketRequester requester) {
        clients.put(clientId, requester);
    }

    public RSocketRequester getClient(String clientId) {
        return clients.get(clientId);
    }
}
