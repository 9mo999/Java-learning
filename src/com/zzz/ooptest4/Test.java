package com.zzz.ooptest4;

public class Test {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("张三");
        student.setAge(18);
        System.out.println("姓名：" + student.getName() + ", 年龄：" + student.getAge());
        student.study();
        student.eat();
        student.sleep();
        Student student2 = new Student("李四", 20);
        System.out.println("姓名：" + student2.getName() + ", 年龄：" + student2.getAge());
        student2.study();
        student2.eat();
        student2.sleep();
    }
}
