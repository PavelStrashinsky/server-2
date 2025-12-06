package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity @Data @Table(name = "departments")
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "department") private List<Employee> employees;
}
