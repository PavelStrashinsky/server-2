package com.bank.core.domain;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Data @Table(name = "employee_skills")
public class EmployeeSkill {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "employee_id") private Employee employee;
    @ManyToOne @JoinColumn(name = "skill_id") private Skill skill;
    private Integer level;
}
