package test;

import java.util.Random;
import java.util.Scanner;

public class test8 {
    public static void main(String[] args) {
        int[] lotteryNumber = createlotteryNumber();
        int[] mylotteryNumber = buylotteryNumber();
        getWinnerNumber(lotteryNumber, mylotteryNumber);
    }

    public static void getWinnerNumber(int[] arr1, int[] arr2) {
        int count1 = getCount(arr1, arr2, 0, 4);
        int count2 = getCount(arr1, arr2, 5, 6);
        if (count1 == 5 && count2 == 2) {
            System.out.println("恭喜你，中了一等奖");
        } else if (count1 == 5 && count2 == 1) {
            System.out.println("恭喜你，中了二等奖");
        } else if (count1 == 5 && count2 == 0 || count1 == 4 && count2 == 2) {
            System.out.println("恭喜你，中了三等奖");
        } else if (count1 == 4 && count2 == 1 || count1 == 3 && count2 == 2) {
            System.out.println("恭喜你，中了四等奖");
        } else if (count1 == 3 && count2 == 1 || count1 == 2 && count2 == 2 || count1 == 4 && count2 == 0) {
            System.out.println("恭喜你，中了五等奖");
        } else if (count1 == 3 && count2 == 0 || count1 == 1 && count2 == 2 || count1 == 2 && count2 == 1 || count1 == 0 && count2 == 2) {
            System.out.println("恭喜你，中了六等奖");
        } else {
            System.out.println("很遗憾，没有中奖");
        }
    }

    public static int getCount(int[] arr1, int[] arr2, int start, int end) {
        int count = 0;
        for (int i = 0; i < 5; i++) {
            boolean flag = contains(arr2[i], arr1, start, end);
            if (flag) {
                count++;
            }
        }
        return count;
    }

    public static int[] buylotteryNumber() {
        int arr[] = new int[7];
        for (int i = 0; i < 5; i++) {
            System.out.println("请输入前区第" + (i + 1) + "个彩票号码：");
            arr[i] = inspectionNumber(arr, 1, 35, 0, 4);
        }
        for (int i = 0; i < 2; i++) {
            System.out.println("请输入后区第" + (i + 1) + "个号码：");
            arr[i + 5] = inspectionNumber(arr, 1, 12, 5, 6);
        }
        return arr;
    }

    public static int inspectionNumber(int[] arr, int min, int max, int start, int end) {
        Scanner sc = new Scanner(System.in);
        int number = 0;
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("您输入的号码有误，请重新输入：");
                sc.next();
                continue;
            }
            number = sc.nextInt();
            if (number < min || number > max) {
                System.out.println("您输入的号码不在范围中，请重新输入：");
                continue;
            }
            boolean flag = contains(number, arr, start, end);
            if (flag) {
                System.out.println("您输入的号码重复，请重新输入：");
                continue;
            }
            break;
        }
        return number;
    }

    public static int[] createlotteryNumber() {
        int[] arr = new int[7];
        Random r = new Random();
        for (int i = 0; i < 5; ) {
            int number = r.nextInt(1, 36);
            boolean flag = contains(number, arr, 0, 4);
            if (!flag) {
                arr[i] = number;
                i++;
            }
        }
        for (int i = 0; i < 2; i++) {
            int number = r.nextInt(1, 13);
            boolean flag = contains(number, arr, 5, 6);
            if (!flag) {
                arr[i + 5] = number;
            }
        }
        return arr;
    }

    public static boolean contains(int number, int[] arr, int start, int end) {
        for (int i = start; i < end; i++) {
            if (number == arr[i]) {
                return true;
            }
        }
        return false;
    }
}
