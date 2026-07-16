package com.taskflow.todo.entity;


import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    @NotBlank(message="This field cannot be left empty")
    private String title;
    @Column(length=1000)
    @Size(max=500,message="Maximum 500 characters")
    private String description;
    @Enumerated(EnumType.STRING)
    @NotNull(message="select a priority")
    private Priority priority;
    @Enumerated(EnumType.STRING)
    private Status status;
    @NotNull(message="select a Due date")
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        if (status == null) {
            status = Status.PENDING;
        }

        if (priority == null) {
            priority = Priority.MEDIUM;
        }

        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
