package com.todo.todolist.controller;

import com.todo.todolist.model.TodoModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;



    @RestController
    @RequestMapping("/todos")
    //pesquisar oque faz o CrossOrigin
    @CrossOrigin
    public class TodoController {
        private List <TodoModel> todos = new ArrayList<>();
        private Long counter = 1L;
        //listar tarefas

        @GetMapping
        public List<TodoModel> getAll(){
            return todos;
        }

        //criar tarefa
        @PostMapping
        public TodoModel create(@RequestBody TodoModel todo) {
            if (todo.getTitle() == null || todo.getTitle().isEmpty()) {
                throw new RuntimeException("Titulo nao pode ser vazio");
            }

            todo.setId(counter++);
            todos.add(todo);
            return todo;
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
            boolean removed = todos.removeIf(t -> t.getId().equals(id));

            if (!removed) {
                throw new RuntimeException("Tarefa nao encontrada");
            }
        }
        @PutMapping("/{id}")
        public TodoModel update(@PathVariable Long id, @RequestBody TodoModel updatedTodo) {

            if (updatedTodo.getTitle() == null || updatedTodo.getTitle().isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Titulo nao pode ser vazio");
            }

            for (TodoModel todo : todos) {
                if (todo.getId().equals(id)) {

                    todo.setTitle(updatedTodo.getTitle());

                    if (updatedTodo.getDescription() != null)
                        todo.setDescription(updatedTodo.getDescription());

                    if (updatedTodo.getCompleted() != null)
                        todo.setCompleted(updatedTodo.getCompleted());

                    return todo;
                }
            }

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa nao encontrada");
        }


    }