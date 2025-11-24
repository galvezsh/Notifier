package com.galvezsh.rest.infrastructure.adapters.out.persistence.entity;


import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reminders", indexes = {
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_due_date", columnList = "dueDate")
})
@Data
@NoArgsConstructor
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
