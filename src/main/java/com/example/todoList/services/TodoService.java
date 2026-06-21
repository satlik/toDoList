package com.example.todoList.services;

import com.example.todoList.entity.toDoEntity;
import com.example.todoList.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<toDoEntity> findAll(){
        return todoRepository.findAll();
    }

     public toDoEntity save(toDoEntity todo){
        return todoRepository.save(todo);
     }

     public void deleteById(Long id){
        todoRepository.deleteById(id);
     }
}
