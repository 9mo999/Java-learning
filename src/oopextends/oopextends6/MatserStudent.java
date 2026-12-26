package oopextends.oopextends6;

import java.net.http.StreamLimitException;

public class MatserStudent extends Student {
    public MatserStudent() {
    }

    public MatserStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("硕士生正在学习");
    }

    @Override
    public void sleep() {
        System.out.println("硕士生正在豪华公寓睡觉");
    }
}
