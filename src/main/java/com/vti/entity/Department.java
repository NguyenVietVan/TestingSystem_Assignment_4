package com.vti.entity;
public class Department {
    private int id;
    private String name;
    // a) Constructor không có parameter
    public Department() {
    }
    // b) Constructor có name, id default = 0
    public Department(String name) {
        this.id = 0;
        this.name = name;
    }
    // Getter Setter
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
