package oopextends.oopestends5;

public class student extends Person {
    String grade;

    public student(String grade, String name, int age) {
        super(name, age);
        this.grade = grade;
        System.out.println("学生类有参构造方法");
    }
    public student(){
        super();
        System.out.println("学生类无参构造方法");
    };
}
