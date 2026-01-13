package com.accenture.task_manager.service;

import com.accenture.task_manager.entity.Task;
import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    List<Task> getAllTasks();
    Task updateStatus(Long id, String status);
    void deleteTask(Long id);

    Task updateTask(Long id, Task updatedTask);
}
