package com.example.thread.User.model;

public class ForgotPasswordRequest {
    private String email;
    private String userPassword;
    private String passwordTokengiven;

    public ForgotPasswordRequest() {
        super();
    }

    public ForgotPasswordRequest(String email, String password, String passwordTokengiven) {
        super();
        this.email = email;
        this.userPassword = password;
        this.passwordTokengiven = passwordTokengiven;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordTokengiven() {
        return passwordTokengiven;
    }

    public void setPasswordTokengiven(String passwordTokengiven) {
        this.passwordTokengiven = passwordTokengiven;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

}
