package com.evalx.todolist.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evalx.todolist.model.Todo;
import com.evalx.todolist.repository.TodoRepository;

@Service
public class TodoService {

    @Autowired
    private TodoRepository repo;

    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    public Todo addTodo(Todo todo) {
        return repo.save(todo);
    }

    public Todo updateTodo(Long id, Todo todo) {
        Todo t = repo.findById(id).orElseThrow();
        t.setTitle(todo.getTitle());
        t.setCompleted(todo.isCompleted());
        return repo.save(t);
    }

    public void deleteTodo(Long id) {
        repo.deleteById(id);
    }
}
