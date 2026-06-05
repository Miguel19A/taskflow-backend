package com.taskflow.service;

import com.taskflow.entity.Task;
import com.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;

    }

    public Task saveTask(Task task){

        return taskRepository.save(task);

    }

    public List<Task> findAll(){

        return taskRepository.findAll();
    }

    public Optional<Task> findById(Long id){

        return taskRepository.findById(id);
    }

    public void deleteById(Long id){

        taskRepository.deleteById(id);
    }

    public Task upDate(Task task, Long id){

        Optional<Task> existTask = findById(id);

        Task foundTask = existTask.get();

        foundTask.setTitle(task.getTitle());
        foundTask.setStatus(task.getStatus());
        foundTask.setDescription(task.getDescription());

        saveTask(foundTask);


        return foundTask;
    }
}


