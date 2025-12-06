package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data @Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate deadline;
    private String status;
}
