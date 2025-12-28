package com.todoapp.repository;

import com.todoapp.model.Priority;
import com.todoapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByPriority(Priority priority);

    List<Task> findByCompleted(boolean completed);

    List<Task> findByPriorityAndCompleted(Priority priority, boolean completed);

    List<Task> findAllByOrderByCreatedAtDesc();
}
