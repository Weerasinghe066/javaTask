package com.example.java.task.model.dto;

import com.example.java.task.common.constants.AppConstants;

import java.util.List;

public class JwtResponse {

    private String token;

    private Integer userID;

    private String type;

    private String userName;

    private String email;

    private List<AppConstants.Role> role;

    public JwtResponse(String token, Integer userID, String userName, String email, List<AppConstants.Role> role) {
        this.token = token;
        this.userID = userID;
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<AppConstants.Role> getRole() {
        return role;
    }

    public void setRole(List<AppConstants.Role> role) {
        this.role = role;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }
}
