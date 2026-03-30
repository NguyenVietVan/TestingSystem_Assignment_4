package com.vti.backend;
import com.vti.entity.*;
import java.util.Date;
import java.util.Scanner;

public class Exercise1 {
    public void main(String[] args) {
        Exercise1 ex1 = new Exercise1();
        ex1.question1();
        ex1.question2();
        ex1.question3();
    }
    public void question1() {
        Department d1 = new Department();
        Department d2 = new Department("Sale");
        Department d3 = new Department("Test");
        System.out.println("Department created!");
        System.out.println("d1:"+d1);
        System.out.println("d2:"+d2);
    }

    public void question2() {
        Account acc1 = new Account();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập email cho acc2: ");
        String email2 = scanner.nextLine();
        Account acc2 = new Account(2,"nhập email"+ email2 , "username2", "firtname2","lastname 2");
        Position pos3 = Position.TEST;
        Account acc3 = new Account(3, "email3", "username3", "fullname3","lastname 3",pos3);
        Position pos4 = Position.DEV;
        Account acc4 = new Account(3, "email3", "username3", "fullname3","lastnam4",
                pos4, new Date());
        System.out.println("acc2"+ acc2);
        System.out.println("acc4"+ acc4);
    }
    public void question3() {
        Account creator = new Account();
        Account[] accs = new Account[2];
        accs[0] = new Account();
        accs[1] = new Account();
        Group g1 = new Group();
        Group g2 = new Group("Group1", creator, accs, new Date());
        String[] usernames = {"userA", "userB", "userC"};
        Group g3 = new Group("Group2", creator, usernames, new Date());
        System.out.println("Groups created!");
    }
}
