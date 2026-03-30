package com.vti.entity;

public class Circle {
    private int cong;
    private double radius;
    private String color;
    public static final Double PI = 3.14;







    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return PI* Math.pow(this.radius,2.0);
    }

    public String getColor() {
        return color;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public void pulsCong(int cong) {
        this.cong = this.cong+ cong;
    }
    public String toString() {
        return "Circle [radius=" + radius + ", color=" + color + "]";
    }

}

