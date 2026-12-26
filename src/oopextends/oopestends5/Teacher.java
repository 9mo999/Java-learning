package oopextends.oopestends5;

public class Teacher extends Person {
    String subject;

    public Teacher() {
        System.out.println("教师类无参构造方法");
    }
    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
        System.out.println("教师类有参构造方法");
    }
}
