package com.ua.autoparts.domain;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("reviews")
public record Review(@Id String id, Long partId, String author, int rating, String text, Instant createdAt) {}
