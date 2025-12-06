package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Data @Table(name = "tasks")
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Integer complexity;
    private String status;
    @ManyToOne @JoinColumn(name = "project_id") private Project project;
}
