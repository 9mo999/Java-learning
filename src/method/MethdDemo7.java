package method;

import java.util.Scanner;

public class MethdDemo7 {
    public static final double PASS_SCORE = 60;   // 及格线
    public static final double MAX_SCORE = 100;   // 最高分
    public static final double MIN_SCORE = 0;   // 最低分
    public static final int STUDENT_COUNT = 10;   // 学生人数

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] scores = new double[STUDENT_COUNT];
        for (int i = 0; i < scores.length; i++) {
            scores[i] = readScore(sc, i + 1);
        }
        sc.close();
        int passSum = passCount(scores);
        double passRate = passRate(scores, passSum);
        double totalScore = totalScore(scores);
        double averageScore = averageScore(scores, totalScore);
        double maxScore = maxScore(scores);
        System.out.printf("通过人数：%d\n", passSum);
        System.out.printf("通过率：%.2f%%\n", passRate);
        System.out.printf("总分：%.2f\n", totalScore);
        System.out.printf("平均分：%.2f\n", averageScore);
        System.out.printf("最高分：%.2f\n", maxScore);
    }

    public static double readScore(Scanner sc, int i) {
        System.out.println("请输入第" + i + "个分数(0-100)：");
        double input;
        while (true) {
            if (!sc.hasNextDouble()) {
                System.out.println("输入的第" + i + "个分数不合法，请重新输入：");
                sc.next();
                continue;
            }
            input = sc.nextDouble();
            if (input < MIN_SCORE || input > MAX_SCORE) {
                System.out.println("输入的第" + i + "个分数不合法，请重新输入:");
                continue;
            }
            return input;
        }
    }

    public static int passCount(double[] scores) {
        int sum = 0;
        for (double score : scores) {
            if (score >= PASS_SCORE) {
                sum++;
            }
        }
        return sum;
    }

    public static double passRate(double[] scores, int passSum) {
        return (double) passSum / scores.length * 100;
    }

    public static double totalScore(double[] scores) {
        double total = 0;
        for (double score : scores) {
            total += score;
        }
        return total;
    }

    public static double averageScore(double[] scores, double totalScore) {
        return totalScore / scores.length;
    }

    public static double maxScore(double[] scores) {
        double max = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }
}
