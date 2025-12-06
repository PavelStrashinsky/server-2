package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data @Table(name = "assignments")
public class Assignment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "task_id") private Task task;
    @ManyToOne @JoinColumn(name = "employee_id") private Employee employee;
    private LocalDate assignedDate;
    private LocalDate completedDate;
}
