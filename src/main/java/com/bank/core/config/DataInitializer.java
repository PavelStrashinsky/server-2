package com.bank.core.config;

import com.bank.core.domain.*;
import com.bank.core.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    @Override
    public void run(String... args) {
        // 1. Создаем пользователя
        if (userRepository.count() == 0) {
            User user = new User();
            user.setUsername("admin");
            user.setPassword("admin123");
            user.setRole("ADMIN");
            user.setEnabled(true);
            userRepository.save(user);
        }

        // 2. Создаем сотрудников
        if (employeeRepository.count() == 0) {
            Employee dev1 = new Employee();
            dev1.setFirstName("Иван");
            dev1.setLastName("Иванов");
            dev1.setEmail("ivan@company.ru");
            dev1.setPosition("Senior Java Developer");
            employeeRepository.save(dev1);

            Employee dev2 = new Employee();
            dev2.setFirstName("Мария");
            dev2.setLastName("Петрова");
            dev2.setEmail("maria@company.ru");
            dev2.setPosition("Frontend Developer");
            employeeRepository.save(dev2);

            Employee dev3 = new Employee();
            dev3.setFirstName("Алексей");
            dev3.setLastName("Сидоров");
            dev3.setEmail("alex@company.ru");
            dev3.setPosition("Junior Developer");
            employeeRepository.save(dev3);
        }

        // 3. Создаем проект
        if (projectRepository.count() == 0) {
            Project project = new Project();
            project.setName("Система планирования ресурсов");
            project.setDescription("Разработка AI-системы для балансировки нагрузки");
            project.setStatus("IN_PROGRESS");
            projectRepository.save(project);

            // 4. Создаем задачи
            Task task1 = new Task();
            task1.setName("Разработать API для планирования");
            task1.setDescription("Реализовать REST API с алгоритмами балансировки");
            task1.setComplexity(5);
            task1.setStatus("PENDING");
            task1.setProject(project);
            taskRepository.save(task1);

            Task task2 = new Task();
            task2.setName("Создать интерфейс управления задачами");
            task2.setDescription("Фронтенд на React с Material-UI");
            task2.setComplexity(3);
            task2.setStatus("PENDING");
            task2.setProject(project);
            taskRepository.save(task2);

            Task task3 = new Task();
            task3.setName("Написать тесты для алгоритмов");
            task3.setDescription("Unit и интеграционные тесты");
            task3.setComplexity(4);
            task3.setStatus("PENDING");
            task3.setProject(project);
            taskRepository.save(task3);
        }
    }
}
