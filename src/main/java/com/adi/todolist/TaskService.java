package com.adi.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    TaskRepository repo;
    //get
    public List<Task> getALL(){
        return repo.findAll();
    }

    public Task getTaskById(Integer id){
        return repo.findById(id).
                orElseThrow(() -> new RuntimeException("Task ont found with id : "+id));
    }

    public List<Task> getTaskByStatus(String status){
        return repo.findByStatus(status);
    }
    //post
    public String addTask(Task task){
        if(task.getTitle()==null || task.getTitle().isBlank()){
            return "Title cannot be empty";
        }
        repo.save(task);
        return "Added successfully";
    }
    //put
    public String updateTask(Integer id,Task updatedtask){
        Task existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found !!"));
        existing.setTitle(updatedtask.getTitle());
        existing.setDescription(updatedtask.getDescription());
        repo.save(existing);
        return "Task updated ";
    }

    //patch - modify par of data
    public String markAsComplete(Integer id){
        Task existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found !!"));
        existing.setStatus("completed");
        repo.save(existing);
        return "task marked as completed";

    }

    //delete
    public String deleteTask(Integer id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Task not found with id: "+ id);
        }
        repo.deleteById(id);
        return "task deleted :(";
    }
}
