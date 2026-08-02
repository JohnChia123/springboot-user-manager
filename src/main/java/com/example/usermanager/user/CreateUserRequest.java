package com.example.usermanager.user;
import jakarta.validation.constraints.NotBlank;

public class CreateUserRequest {
    @NotBlank(message = "Username cannot be empty from Springboot validation")
    private String username;
    @NotBlank(message = "Nickname cannot be empty from Springboot validation")
    private String nickname;

    public CreateUserRequest() {
    }

    public CreateUserRequest(String username, String nickname) {
        this.username = username;
        this.nickname = nickname;
    }

    public String getUsername() {
        return username;
    }

    public String getNickname() {
        return nickname;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}