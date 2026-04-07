package com.abra.dabra.model;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class User {
    @Id
    private UUID id;
    private String name;
    private String surname;
    private String course;
    private LocalDateTime createdAt;
}
