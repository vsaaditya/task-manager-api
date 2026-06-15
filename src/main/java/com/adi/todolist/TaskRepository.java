package com.adi.todolist;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    // custom query — find by status
    List<Task> findByStatus(String status);
}
