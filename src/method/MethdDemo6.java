package method;

import java.util.Scanner;

public class MethdDemo6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int judgeNum = readJudgeNum(sc);
        double[] score = new double[judgeNum];
        for (int index = 0; index < score.length; index++) {
            score[index] = readScore(sc, index + 1);
        }
        double sum = getSum(score);
        double max = getMax(score);
        double min = getMin(score);
        double average = getAverage(max, min, sum, judgeNum);
        System.out.printf("平均分是：%.2f%n", average);
        System.out.printf("最高分是：%.2f%n", max);
        System.out.printf("最低分是：%.2f%n", min);
        System.out.printf("总分是：%.2f%n", sum);
        System.out.printf("注：平均分是去掉一个最高分和一个最低分后的平均值%n");
        sc.close();
    }

    public static int readJudgeNum(Scanner sc) {
        System.out.println("请输入评委人数(5-10人): ");
        while (true) {
            if (sc.hasNextInt()) {
                int judgeNum = sc.nextInt();
                if (judgeNum >= 5 && judgeNum <= 10) {
                    return judgeNum;
                }
            } else {
                sc.next();
            }
            System.out.println("输入的评委人数有误，请重新输入(5-10人): ");
        }
    }

    public static double readScore(Scanner sc, int judgeIndex) {
        System.out.println("请输入第" + judgeIndex + "位评委的打分(0-100)：");
        double input;
        final double MIN_SCORE = 0;
        final double MAX_SCORE = 100;
        while (true) {
            if (!sc.hasNextDouble()) {
                System.out.println("输入第" + (judgeIndex) + "位评委的打分有误，请重新输入");
                sc.next();
                continue;
            }
            input = sc.nextDouble();
            if (input < MIN_SCORE || input > MAX_SCORE) {
                System.out.println("输入第" + (judgeIndex) + "位评委的打分" + input + "有误，请重新输入");
                continue;
            }
            break;
        }
        return input;
    }

    public static double getMax(double[] score) {
        double max = score[0];
        for (int i = 1; i < score.length; i++) {
            if (score[i] > max) {
                max = score[i];
            }
        }
        return max;
    }

    public static double getMin(double[] score) {
        double min = score[0];
        for (int i = 1; i < score.length; i++) {
            if (score[i] < min) {
                min = score[i];
            }
        }
        return min;
    }

    public static double getSum(double[] score) {
        double sum = 0;
        for (int i = 0; i < score.length; i++) {
            sum += score[i];
        }
        return sum;
    }

    public static double getAverage(double max, double min, double sum, int judgeNum) {
        return (sum - max - min) / (judgeNum - 2);
    }
}
