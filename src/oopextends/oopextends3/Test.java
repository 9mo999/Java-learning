package oopextends.oopextends3;

public class Test {
    public static void main(String[] args) {
        FirstGenerationPhone f = new FirstGenerationPhone();
        f.Call();
        System.out.println("------------");
        SecondGenerationPhone s = new SecondGenerationPhone();
        s.Call();
        s.sendSMS();
        System.out.println("------------");
        ThirdGenerationPhone t = new ThirdGenerationPhone();
        t.Call();
        t.sendSMS();
    }
}
