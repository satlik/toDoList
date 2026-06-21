package com.example.todoList.controller;

import com.example.todoList.entity.toDoEntity;
import com.example.todoList.services.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
@CrossOrigin(origins = "http://localhost:5173")
public class TodoController {
    @Autowired
    private TodoService todoService;
    @PostMapping()
    public toDoEntity saveTodo(@RequestBody toDoEntity toDo){
        return todoService.save(toDo);
    }

    @GetMapping
    public List<toDoEntity> getAllTodo(){
        return todoService.findAll();
    }

    @DeleteMapping("/{id}")
    public void removeToDo(@PathVariable Long id){
        todoService.deleteById(id);
    }


}
