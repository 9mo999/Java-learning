package oopextends.oopestends2;

public class Test {
    public static void main(String[] args) {
        Android a= new Android();
        a.brand ="Samsung";
        a.price = 1000;
        System.out.println(a.brand + " " + a.price);
        a.useGooglePlay();
        a.call();
        a.sendMessage();
        IOS i = new IOS();
        i.brand ="Apple";
        i.price = 1500;
        System.out.println(i.brand + " " + i.price);
        i.useAppStore();
        i.call();
        i.sendMessage();
        Laptop l = new Laptop();
        l.brand ="Dell";
        l.price = 800;
        System.out.println(l.brand + " " + l.price);
        l.coding();
    }
}
