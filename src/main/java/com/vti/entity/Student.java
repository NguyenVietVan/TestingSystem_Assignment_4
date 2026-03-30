package com.vti.entity;

public class Student {
    private int id;
    private String name;
    private String hometown;
    private Float score;

    public Student(int id, String name, String hometown, Float score) {
        this.id = id;
        this.name = name;
        this.hometown = hometown;
        this.score = (float) 0;
    }
    public Student() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getHometown() {
        return hometown;
    }

    public Float getScore() {
        return score;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHometown(String hometown) {
        this.hometown = hometown;
    }

    public void setScore(Float score) {
        this.score = score;
    }
    public void plusScore(Float score) {
        this.score = this.score+score;
    }


    @Override
    public String toString() {
        String hang = null;
        if (this.score < 4) {
            hang ="yếu";
        } else if (this.score<6) {
            hang = "Trung bình";
        } else if (this.score<8) {
            hang = "Khá";
        } else { hang = "Giỏi";
        }
        return "Student [id=" + id + ", name=" + name + ", hometown=" +

                hometown + ", score=" + score + ", Xếp loại=" + hang + "]";
    }
}
