package com.accenture.task_manager.service;

import com.accenture.task_manager.entity.Task;
import com.accenture.task_manager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Task updateStatus(Long id, String status) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(status);
        return repository.save(task);
    }


    @Override
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setDeadline(updatedTask.getDeadline());
        task.setRemark(updatedTask.getRemark());

        return repository.save(task);
    }

}
