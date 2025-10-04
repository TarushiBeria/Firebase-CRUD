package com.example.assignment2;

public class Task {
    private String key, taskk, priority;

    public Task(String key, String task, String priority) {
        this.key = key;
        this.taskk = task;
        this.priority = priority;
    }

    public Task() {

    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getTask() {
        return taskk;
    }

    public void setTask(String task) {
        this.taskk = task;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
