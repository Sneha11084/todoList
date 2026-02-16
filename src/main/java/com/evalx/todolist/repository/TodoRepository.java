package com.evalx.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.evalx.todolist.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
