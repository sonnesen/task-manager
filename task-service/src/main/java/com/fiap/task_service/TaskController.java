package com.fiap.task_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.fiap.task_service.tasks.api.TasksApi;
import com.fiap.task_service.tasks.dto.CreateTaskRequestDTO;
import com.fiap.task_service.tasks.dto.PaginatedResultDTO;
import com.fiap.task_service.tasks.dto.TaskDTO;
import com.fiap.task_service.tasks.dto.UpdateTaskRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class TaskController implements TasksApi {

    private final TaskService taskService;

    @Override
    public ResponseEntity<Void> cancelTask(final Long taskId) {
        taskService.cancelTask(taskId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> completeTask(final Long taskId) {
        taskService.completeTask(taskId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<TaskDTO> createTask(@Valid final CreateTaskRequestDTO body) {
        return ResponseEntity.ok(taskService.createTask(body));
    }

    @Override
    public ResponseEntity<Void> executeTask(final Long taskId) {
        taskService.executeTask(taskId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<PaginatedResultDTO> getAllTasks(final Integer page,
                                                          final Integer size,
                                                          final String sort,
                                                          final String status,
                                                          final Long userId) {
        return ResponseEntity.ok(taskService.getAllTasks(page, size, sort, status, userId));
    }

    @Override
    public ResponseEntity<TaskDTO> getTask(final Long taskId) {
        return ResponseEntity.ok(taskService.getTask(taskId));
    }

    @Override
    public ResponseEntity<TaskDTO> updateTask(final Long taskId,
            @Valid final UpdateTaskRequestDTO body) {
        return ResponseEntity.ok(taskService.updateTask(taskId, body));
    }
}
