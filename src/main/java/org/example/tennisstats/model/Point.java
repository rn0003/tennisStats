package org.example.tennisstats.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Point")
public record Point(@Id String id,
                    int set,
                    int game,
                    String serverId,
                    int serveNumber,
                    String servePlacement,
                    String winnerId,
                    String pointOutcome) {
}
