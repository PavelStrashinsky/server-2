package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity @Data @Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    @OneToOne @JoinColumn(name = "user_id") private User user;
    @ManyToOne @JoinColumn(name = "department_id") private Department department;
    @OneToMany(mappedBy = "employee") private List<EmployeeSkill> skills;
}
