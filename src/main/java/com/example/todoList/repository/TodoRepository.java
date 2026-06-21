package com.example.todoList.repository;

import com.example.todoList.entity.toDoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<toDoEntity, Long> {
}
