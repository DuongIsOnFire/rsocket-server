package org.example.server.domain;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Metadata {
    private int id;
    private String name;
}
