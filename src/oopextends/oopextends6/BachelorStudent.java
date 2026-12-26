package oopextends.oopextends6;

public class BachelorStudent extends Student {
    public BachelorStudent() {
    }

    public BachelorStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("本科学生正在学习");
    }
}
