package com.taskflow.controller;

import com.taskflow.entity.Task;
import com.taskflow.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;

    }

    @PostMapping
    public Task saveTask(@RequestBody Task task){

        return  taskService.saveTask(task);
    }


    @GetMapping
    public List<Task> findAll(){

        return taskService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Task> findById(@PathVariable Long id){

        return  taskService.findById(id);

    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){

        taskService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Task upDate(@RequestBody Task task, @PathVariable Long id){

        return taskService.upDate(task, id);
    }


}
