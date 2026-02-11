package com.crio.coderhack.dto;

public class UserRequest {
    private String userId;
    private String username;

    public UserRequest() {}
    public UserRequest(String userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
