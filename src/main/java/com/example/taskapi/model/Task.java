package com.example.taskapi.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data                          // Lombok: generates getters, setters, toString, equals
@Entity                        // Marks this class as a database table
@Table(name = "tasks")         // The table will be named "tasks"
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto-increment id
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)   // store enum as "TODO", not 0/1/2
    @Column(nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskPriority priority;

    @CreationTimestamp             // automatically set when task is created
    private LocalDateTime createdAt;

    @UpdateTimestamp               // automatically updated on every save
    private LocalDateTime updatedAt;
}
