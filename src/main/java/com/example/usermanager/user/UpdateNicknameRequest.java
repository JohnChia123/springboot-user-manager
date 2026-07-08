package com.example.usermanager.user;

public class UpdateNicknameRequest {
    private String nickname;

    public UpdateNicknameRequest() {
    }

    public UpdateNicknameRequest(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}