package com.laura.taskmanager.Controller;

import com.laura.taskmanager.DTO.TaskRequest;
import com.laura.taskmanager.DTO.UpdateStatusRequest;
import com.laura.taskmanager.Facade.TaskFacade;
import com.laura.taskmanager.Model.Task;
import com.laura.taskmanager.Service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskFacade facade;

    public TaskController(TaskFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public List<Task> getAll() {
        return facade.findAll();
    }

    @PostMapping
    public Task create(@RequestBody TaskRequest request) {
        return facade.create(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        facade.delete(id);
    }

    @PatchMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id,
                             @RequestBody UpdateStatusRequest request) {

        return facade.updateStatus(id, request);
    }
}