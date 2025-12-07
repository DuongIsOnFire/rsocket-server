package org.example.server;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.server.domain.Metadata;
import org.example.server.domain.User;
import org.example.server.repository.ClientRepository;
import org.example.server.service.FilePushService;
import org.example.server.service.NotifyService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeTypeUtils;
import reactor.core.publisher.Flux;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class ConsoleInputRunner implements CommandLineRunner {
    private final NotifyService notifyService;
    private final FilePushService filePushService;
    private final ClientRepository clientRepo;

    @Override
    public void run(String... args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {

                Metadata metadata = Metadata.builder().id(1).name("Test data").build();
                User user = User.builder().username("admin").build();

                System.out.print("Enter command (send <clientId> <path>): ");
                String line = scanner.nextLine();

                if (!line.startsWith("send")) continue;

                String[] parts = line.split(" ", 3);
                if (parts.length < 3) {
                    System.out.println("Invalid command");
                    continue;
                }

                String clientId = parts[1];
                String path = parts[2];

                RSocketRequester requester = clientRepo.getClient(clientId);
                if (requester == null) {
                    System.out.println("Client not found: " + clientId);
                    continue;
                }

                Flux<DataBuffer> fileFlux = filePushService.readFile(path);


                requester
                        .route("receive-file")
                        .data(fileFlux)
                        .retrieveFlux(String.class)
                        .last()
                        .subscribe(msg -> System.out.println("[Server] Client replied: " + msg));
            }
        } catch (Exception e) {
            System.err.println("[Server] Error: " + e.getMessage());
        }
    }
}
