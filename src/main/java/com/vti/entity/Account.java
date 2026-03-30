package com.vti.entity;

import java.util.Date;
public class Account {
    private int id;
    private String email;
    private String username;
    private String firstName;
    private String lastName;
    private String fullName;
    private Position position;
    private Date createDate;
    // a) Constructor không parameter
    public Account() {
    }
    // b) Constructor cơ bản
    public Account(int id, String email, String username, String firstName, String lastName) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = firstName + " " + lastName;
    }
    // c) Có position, createDate = now
    public Account(int id, String email, String username, String firstName, String lastName, Position position) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.createDate = new Date();
    }
    // d) Full constructor
    public Account(int id, String email, String username, String firstName, String lastName, Position position, Date createDate) {
        this(id, email, username, firstName, lastName, position);
        this.createDate = createDate;
    }
    // Getter Setter

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return fullName;
    }

    public Position getPosition() {
        return position;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public String getUsername() {
        return username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", fullName='" + fullName + '\'' +
                ", position=" + position +
                ", createDate=" + createDate +
                '}';
    }
}


