package org.example.server.service;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FilePushService {

    public Flux<DataBuffer> readFile(String absolutePath) {
        Path path = Paths.get(absolutePath);
        DefaultDataBufferFactory factory = new DefaultDataBufferFactory();

        return DataBufferUtils.read(path, factory, 4096)
                .doOnSubscribe(s -> System.out.println("[Server] Start streaming file..."))
                .doOnComplete(() -> System.out.println("[Server] File stream completed"))
                .doOnError(e -> System.out.println("[Server] Error reading file: " + e.getMessage()));
    }
}

