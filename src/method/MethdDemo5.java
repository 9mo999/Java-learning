package method;

public class MethdDemo5 {
    public static void main(String[] arge) {
        double len1 = 10.5;
        double width1 = 5.5;
        double len2 = 20.5;
        double width2 = 10.5;
        double area1 = getArea(len1, width1);
        double area2 = getArea(len2, width2);
        if (area1 > area2) {
            System.out.println("第一个长方形更大");
        } else if (area1 < area2) {
            System.out.println("第二个长方形更大");
        } else {
            System.out.println("两个长方形面积相等");
        }
    }

    public static double getArea(double len, double width) {
        return len * width;
    }
}
