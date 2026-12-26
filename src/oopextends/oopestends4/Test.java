package oopextends.oopestends4;

public class Test {
    public static void main(String[] args) {
        Phone p = new Phone();
        p.name = "小米";
        p.price = 1999;
        System.out.println(p.payment());
        Laptop l = new Laptop();
        l.name = "联想";
        l.price = 4999;
        System.out.println(l.payment());
        PAD pad = new PAD();
        pad.name = "华为";
        pad.price = 2999;
        System.out.println(pad.payment());
    }

}
