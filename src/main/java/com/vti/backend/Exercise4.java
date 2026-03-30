package com.vti.backend;
import com.vti.entity.Date;
import com.vti.entity.Account2;
import com.vti.entity.Circle;
import com.vti.entity.Student;

public class Exercise4 {
    public void question1(){
        Student stu1 = new Student(1, "name", "H1", 0f);
        stu1.plusScore(1f);
        Student stu2 = new Student(2, "name", "H1", 0f);
        stu2.plusScore(7f);
        Student stu3 = new Student(3, "name", "H1", 0f);
        stu3.plusScore(9f);
        System.out.println(stu1);
        System.out.println(stu2);
        System.out.println(stu3);
    }
    public void question2() {
        System.out.println("---Demo Circle ----");
        Circle circle = new Circle(2.0, "red");
        System.out.println("Diện tích hình tròn là: " + circle.getArea());
        System.out.println("---- Demo AccountQues2 -----");
        Account2 accQues1 = new Account2("1", "accQues1", 10);
        Account2 accQues2 = new Account2("2", "accQues2", 20);
        System.out.println(
                "Số tiền ban đầu của: accQues1: " + accQues1.getBalance() +"," + " accQues2: " + accQues2.getBalance());
        accQues1.credit(50);
        System.out.println("Balace của accQues1 sau khi Credit 50: " + accQues1.getBalance());
        accQues1.debit(20);
        System.out.println("Balace của accQues1 sau khi debit 20: " + accQues1.getBalance());
        System.out.println("accQues1 chuyển 20 cho accQues2: ");
        accQues1.tranfer(accQues2, 20);
        System.out.println("Sau khi chuyển số tiền của accQues1: " + accQues1.getBalance() + " accQues2: " + accQues2.getBalance());
// đoạn này cần hỏi
        System.out.println("---- Demo Date -----");
        Date date1 = new Date(25, 04, 1988);
        System.out.println("Bạn vừa tạo ngày: " + date1);
        System.out.println("Check năm nhuận: ");
        if (date1.isLeapYear()) {
            System.out.println("Đây là năm nhuận");
        } else {
            System.out.println("Đây không phải là năm nhuận");
        }
    }
}
