package test;

import java.util.Scanner;
import java.util.Random;

public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = readTotal(sc);
        int count = readCount(sc, total);
        int[] money = new int[count];
        Random r = new Random();
        for (int i = 0; i < money.length; i++) {
            if (count == 1) {
                money[i] = total;
            } else {
                money[i] = drawMoney(total, count, r);
                total -= money[i];
                count--;
            }
        }
        for (int i = 0; i < money.length; i++) {
            System.out.println("第" + (i + 1) + "个红包金额为：" + money[i] / 100.0 + "元");
        }
    }

    public static int readTotal(Scanner sc) {
        System.out.print("请输入红包总金额(大于0,单位元)：");
        while (true) {
            String input = sc.next().trim();
            if (input.matches("\\d+(\\.\\d{1,2})?")) {
                double totalD = Double.parseDouble(input);
                if (totalD > 0) {
                    return (int) Math.round(totalD * 100);
                }
            }
            System.out.print("输入有误，请重新输入：");
        }
    }

    public static int readCount(Scanner sc, int total) {
        System.out.print("请输入红包个数(大于0)：");
        while (true) {
            if (sc.hasNextInt()) {
                int count = sc.nextInt();
                if (count <= total && count > 0) {
                    return count;
                }
                System.out.print("输入有误，请重新输入：");
                continue;
            }
            sc.next();
            System.out.print("输入有误，请重新输入：");
        }
    }

    public static int drawMoney(int remainMoney, int remainPeople, Random r) {
        //随机上限=平均2倍，且保证剩下每人至少1分
        int max = remainMoney / remainPeople * 2;
        max = Math.min(max, remainMoney - remainPeople + 1);
        int money = r.nextInt(max) + 1;
        return money;
    }
}
