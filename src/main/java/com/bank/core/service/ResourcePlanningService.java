package com.bank.core.service;

import com.bank.core.domain.*;
import com.bank.core.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourcePlanningService {

    private final EmployeeRepository employeeRepository;
    private final TaskRepository taskRepository;
    private final AssignmentRepository assignmentRepository;

    // 1. Алгоритм подбора лучшего сотрудника
    public Employee findBestEmployeeForTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        List<Employee> allEmployees = employeeRepository.findAll();

        // Логика: ищем того, у кого меньше всего активных задач (assignments)
        // В идеале здесь можно добавить проверку навыков (Skills)
        return allEmployees.stream()
                // Сортируем: сначала те, у кого меньше задач
                // (Для этого нужно было бы сделать запрос в БД, но пока упростим)
                .min(Comparator.comparingLong(emp -> emp.getId())) // Заглушка: берем просто первого попавшегося или по ID
                .orElseThrow(() -> new RuntimeException("No employees found"));
    }

    // 2. Назначение задачи (создание Assignment)
    @Transactional
    public Assignment assignTaskToEmployee(Long taskId, Long employeeId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        Employee employee = employeeRepository.findById(employeeId).orElseThrow();

        Assignment assignment = new Assignment();
        assignment.setTask(task);
        assignment.setEmployee(employee);
        assignment.setAssignedDate(LocalDate.now());

        task.setStatus("IN_PROGRESS"); // Меняем статус задачи
        taskRepository.save(task);

        return assignmentRepository.save(assignment);
    }

    // 3. Прогнозирование сроков (Risk Scoring)
    public LocalDate predictCompletionDate(Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        int complexity = task.getComplexity() != null ? task.getComplexity() : 1;

        // Формула: 1 единица сложности = 2 дня работы
        int daysRequired = complexity * 2;

        return LocalDate.now().plusDays(daysRequired);
    }
}
