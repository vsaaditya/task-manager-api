package com.adi.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    TaskService service;

    @GetMapping("/all")
    public List<Task> getAllTasks(){
        return service.getALL();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Integer id){
        return service.getTaskById(id);
    }

    @GetMapping("/filter")
    public List<Task> getByStatus(@RequestParam String status){
        return service.getTaskByStatus(status);
    }

    @PostMapping("/add")
    public String addTask(@RequestBody Task task){
        return service.addTask(task);
    }

    @PatchMapping("/{id}")
    public String markAsCompleted(@PathVariable Integer id){
        return service.markAsComplete(id);
    }

    @DeleteMapping("/{id}")
    public  String deleteTax(@PathVariable Integer id){
        return service.deleteTask(id);
    }

}
