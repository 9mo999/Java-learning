package com.zzz.opptest2;

public class Student {
    private String name;
    private int age;
    private int height;
    private int weight;
    public void setName(String value){
        name = value;
    }
    public String getName(){
        return name;
    }
    public void setAge(int value){
        age = value;
    }
    public int getAge(){
        return age;
    }
    public void setHeight(int value){
        height = value;
    }
    public int getHeight(){
        return height;
    }
    public void setWeight(int value){
        weight = value;
    }
    public int getWeight(){
        return weight;
    }
    public void study(){
        System.out.println(name+"正在学习");
    }
}
