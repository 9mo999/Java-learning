package method;

import java.util.Scanner;

public class MethodDemo8 {
    public static final double MIN_WEIGHT = 0;
    public static final int BASE_FEE = 10;
    public static final double MID_PRICE = 2;
    public static final double HEAVY_PRICE = 1.5;

    public static void main(String[] args) {
        double weight = readWeight();
        if (weight <= 1) {
            System.out.println("费用为：" + baseFee());
        } else if (weight <= 5) {
            System.out.println("费用为：" + midFee(weight));
        } else {
            System.out.println("费用为：" + heavyFee(weight));
        }
    }

    public static double readWeight() {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入重量(大于0)：");
        while (true) {
            if (sc.hasNextDouble()) {
                double weight = sc.nextDouble();
                if (weight > MIN_WEIGHT) {
                    return weight;
                }
                System.out.print("重量必须大于0：");
                continue;
            } else {
                System.out.print("请输入数字：");
                sc.next();
                continue;
            }
        }
    }

    public static int baseFee() {
        return BASE_FEE;
    }

    public static double midFee(double weight) {
        double extraWeight = Math.ceil(weight - 1);
        return extraWeight * MID_PRICE + BASE_FEE;
    }

    public static double heavyFee(double weight) {
        double feeUnder5 = midFee(5);
        double extraWeight = Math.ceil(weight - 5);
        return extraWeight * HEAVY_PRICE + feeUnder5;
    }
}
