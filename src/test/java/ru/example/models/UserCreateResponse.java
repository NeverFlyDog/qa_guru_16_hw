package ru.example.models;

import lombok.Data;

@Data
public class UserCreateResponse {
    private String name;
    private String job;
    private String id;
    private String createdAt;
}
