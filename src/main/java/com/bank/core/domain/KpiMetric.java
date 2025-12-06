package com.bank.core.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "kpi_metrics")
public class KpiMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private String metricName; // "Tasks Completed", "Bugs Fixed"
    private Double value;      // Значение показателя
    private LocalDate date;
}
