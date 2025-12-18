package com.example.thread.User.model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.example.thread.Connections.model.Connections;
import com.example.thread.Likes.model.Likes;
import com.example.thread.Roles.model.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "user")
public class User {
    @Id
    @Column(nullable = false, updatable = false)
    private String userName;
    @Column(nullable = false, updatable = true)
    private String userFullName;
    @Column(updatable = true)
    private String userPassword;
    @Column(nullable = false, updatable = false, unique = true)
    private String email;
    @Column(nullable = true, updatable = true)
    private String city;
    @Column(nullable = true, updatable = true)
    private String gender;
    @Column(nullable = true, updatable = true)
    private String DOB;
    @Column(nullable = true, updatable = true)
    private String profileImage = "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766038041/defaultProfile.jpg";
    @Column(name = "password_token")
    private String passwordToken;

    @OneToOne
    private Role role;

    @OneToMany(mappedBy = "connector")
    @Column(nullable = true, updatable = true)
    @JsonIgnore
    private List<Connections> connector;

    @OneToMany(mappedBy = "userLiked", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Likes> liked;

    public User() {
        super();
    }

    public User(String userName, String userFullName, String userPassword, String email, String city, String gender,
            String dOB,
            String profileImage, Role role) {
        this.userName = userName;
        this.userFullName = userFullName;
        this.userPassword = userPassword;
        this.email = email;
        this.city = city;
        this.gender = gender;
        this.DOB = dOB;
        this.profileImage = profileImage;
        this.role = role;
    }

    public User(String userName, String userFullName, String userPassword, String email, String city, String gender,
            String dOB,
            String profileImage) {
        this.userName = userName;
        this.userFullName = userFullName;
        this.userPassword = userPassword;
        this.email = email;
        this.city = city;
        this.gender = gender;
        this.DOB = dOB;
        this.profileImage = profileImage;
    }

    public User(String userName, String userFullName, String userPassword, String email) {
        this.userName = userName;
        this.userFullName = userFullName;
        this.userPassword = userPassword;
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String dOB) {
        this.DOB = dOB;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public List<Connections> getConnector() {
        return connector;
    }

    public void setConnector(List<Connections> connector) {
        this.connector = connector;
    }

    public List<Likes> getLiked() {
        return liked;
    }

    public void setLiked(List<Likes> liked) {
        this.liked = liked;
    }

    public String getPasswordToken() {
        return passwordToken;
    }

    public void setPasswordToken(String passwordToken) {
        this.passwordToken = passwordToken;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}
