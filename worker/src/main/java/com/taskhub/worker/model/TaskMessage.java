package com.taskhub.worker.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TaskMessage {
    @JsonProperty("id")
    private int id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("action")
    private String action;

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAction() { return action; }
}
