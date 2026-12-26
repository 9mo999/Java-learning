package oopextends.oopextends6;
import java.util.Scanner;


public class Test {
    public static void main(String[] args) {
        BachelorStudent bs = new BachelorStudent("张三", 20, "大三");
        System.out.println(bs.getName() + " " + bs.getAge() + " " + bs.getGrade());
        bs.study();
        bs.eat();
        bs.sleep();
    }
}
