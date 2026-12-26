package oopextends.oopestends5;

public class Test {
    public static void main(String[] args) {
        student s = new student();
        s.name = "张三";
        s.age = 18;
        s.grade = "高一";
        System.out.println(s.name);
        System.out.println(s.age);
        System.out.println(s.grade);
        Teacher t = new Teacher();
        t.name = "张老师";
        t.age = 35;
        t.subject = "数学";
        System.out.println(t.name);
        System.out.println(t.age);
        System.out.println(t.subject);
    }
}
