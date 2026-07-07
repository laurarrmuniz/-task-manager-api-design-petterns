package com.laura.taskmanager.Service;

import com.laura.taskmanager.DTO.TaskRequest;
import com.laura.taskmanager.DTO.UpdateStatusRequest;
import com.laura.taskmanager.Exception.InvalidStatusTransitionException;
import com.laura.taskmanager.Exception.TaskNotFoundException;
import com.laura.taskmanager.Factory.TaskFactory;
import com.laura.taskmanager.Model.Status;
import com.laura.taskmanager.Model.Task;
import com.laura.taskmanager.Repository.TaskRepository;
import com.laura.taskmanager.Strategy.StatusStrategy;
import com.laura.taskmanager.Strategy.StatusStrategyResolver;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final TaskFactory taskFactory;
    private final StatusStrategyResolver strategyResolver;

    public TaskService(TaskRepository repository,
                       TaskFactory taskFactory,
                       StatusStrategyResolver strategyResolver) {

        this.repository = repository;
        this.taskFactory = taskFactory;
        this.strategyResolver = strategyResolver;
    }

    public List<Task> findAll() {
        return repository.findAll();
    }

    public Task save(TaskRequest request) {

        Task task = taskFactory.createTask(request);

        return repository.save(task);
    }

    public Task updateStatus(Long id, UpdateStatusRequest request) {

        Task task = findById(id);

        StatusStrategy strategy =
                strategyResolver.getStrategy(task.getStatus());

        if (!strategy.canChangeTo(request.getStatus())) {

            throw new InvalidStatusTransitionException(
                    task.getStatus(),
                    request.getStatus());

        }

        task.setStatus(request.getStatus());

        return repository.save(task);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Task findById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(id));

    }
}