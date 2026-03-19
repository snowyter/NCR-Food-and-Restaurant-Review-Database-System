package com.ncrfoodreview.model;

import java.sql.Date;

public class User {
    private String userId;
    private String userType;
    private String name;
    private String username;
    private String email;
    private Date creationDate;

    public User() {
    }

    public User(String userId, String userType, String name, String username, String email, Date creationDate) {
        this.userId = userId;
        this.userType = userType;
        this.name = name;
        this.username = username;
        this.email = email;
        this.creationDate = creationDate;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
