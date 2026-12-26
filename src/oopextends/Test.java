package oopextends;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "zhangsan";
        s.age = 18;
        s.grade = "high school";
        System.out.println(s.name + " " + s.age + " " + s.grade);
        s.eat();
        s.study();
        Teacher t = new Teacher();
        t.name = "lisi";
        t.age = 30;
        t.subject = "Math";
        System.out.println(t.name + " " + t.age + " " + t.subject);
        t.eat();
        t.teach();
    }
}
