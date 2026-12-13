package test;

public class test5 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(calcTrappedWater(arr));
    }

    public static int[] calcLeftMax(int[] arr) {
        int[] leftMax = new int[arr.length];
        int currentMax = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (currentMax > arr[i]) {
                leftMax[i] = currentMax;
            } else {
                leftMax[i] = arr[i];
                currentMax = arr[i];
            }
        }
        return leftMax;
    }

    public static int[] calcRightMax(int[] arr) {
        int[] rightMax = new int[arr.length];
        int currentMax = arr[arr.length - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            if (currentMax > arr[i]) {
                rightMax[i] = currentMax;
            } else {
                rightMax[i] = arr[i];
                currentMax = arr[i];
            }
        }
        return rightMax;
    }

    public static int calcTrappedWater(int[] arr) {
        // 每个位置的积水 = min(左边最高, 右边最高) - 当前柱高
        int[] leftMax = calcLeftMax(arr);
        int[] rightMax = calcRightMax(arr);
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += Math.min(leftMax[i], rightMax[i]) - arr[i];
        }
        return sum;
    }
}
