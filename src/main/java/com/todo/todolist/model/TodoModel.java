package com.todo.todolist.model;

public class TodoModel {
    private Long id;
    private String title;
    private String description;
    private Boolean completed;

    public TodoModel(){}

    public TodoModel(Long id, String title, boolean completed, String description){
        this.completed = completed;
        this.id = id;
        this.description = description;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
}
