package com.example.realtimechat.model;

import java.time.LocalDateTime;

public class User {

    private String username;
    private LocalDateTime joinedAt;

    public User() {
    }

    public User(String username) {
        this.username = username;
        this.joinedAt = LocalDateTime.now();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }
}

