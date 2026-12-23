package com.zzz.opptest2;

public class test {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("张三");
        s.setAge(18);
        s.setHeight(183);
        s.setWeight(60);
        System.out.println(s.getName()+" "+s.getAge()+" "+s.getHeight()+" "+s.getWeight());
        s.study();
        s.setAge(s.getAge() + 1);
        s.setWeight(s.getWeight() + 10);
        s.setAge(s.getAge() + 1);
        s.setWeight(s.getWeight() - 3);
        s.setHeight(s.getHeight() + 2);
        s.setAge(s.getAge() + 1);
        s.setAge(s.getAge() + 1);
        System.out.println(s.getName()+" "+s.getAge()+" "+s.getHeight()+" "+s.getWeight());
      }
}
