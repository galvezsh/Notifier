package com.galvezsh.rest.infrastructure.adapters.out.persistence.entity;


import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
@Data
@AllArgsConstructor
public class ReminderEntity {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    private String title;

    private String description;

    private LocalDateTime dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;

    @Enumerated( EnumType.STRING )
    private ReminderStatus status;

    // Getters / Setters
}
