package com.laura.taskmanager.Facade;

import com.laura.taskmanager.DTO.TaskRequest;
import com.laura.taskmanager.DTO.UpdateStatusRequest;
import com.laura.taskmanager.Model.Task;
import com.laura.taskmanager.Service.TaskService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskFacade {

    private final TaskService taskService;

    public TaskFacade(TaskService taskService) {
        this.taskService = taskService;
    }

    public List<Task> findAll() {
        return taskService.findAll();
    }

    public Task create(TaskRequest request) {
        return taskService.save(request);
    }

    public Task updateStatus(Long id, UpdateStatusRequest request) {
        return taskService.updateStatus(id, request);
    }

    public void delete(Long id) {
        taskService.delete(id);
    }
}