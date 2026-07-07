package com.laura.taskmanager.Factory;

import com.laura.taskmanager.DTO.TaskRequest;
import com.laura.taskmanager.Model.Status;
import com.laura.taskmanager.Model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskFactory {

    public Task createTask(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        // Regra de negócio
        task.setStatus(Status.PENDING);

        return task;
    }
}