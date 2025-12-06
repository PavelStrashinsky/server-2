package com.bank.core.controller;

import com.bank.core.domain.Assignment;
import com.bank.core.domain.Employee;
import com.bank.core.repository.TaskRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/planning")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class ResourcePlanningController {

    // Полный путь к сервису
    private final com.bank.core.service.ResourcePlanningService planningService;
    private final TaskRepository taskRepository;

    @GetMapping("/recommend/{taskId}")
    public Employee recommendEmployee(@PathVariable Long taskId) {
        return planningService.findBestEmployeeForTask(taskId);
    }

    @PostMapping("/assign")
    public Assignment assignTask(@RequestBody AssignRequest request) {
        return planningService.assignTaskToEmployee(request.getTaskId(), request.getEmployeeId());
    }

    @Data
    public static class AssignRequest {
        private Long taskId;
        private Long employeeId;
    }
}
