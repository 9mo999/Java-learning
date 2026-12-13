package test;

public class test7 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(trapTwoPointers(arr));
    }

    public static int trapTwoPointers(int[] arr) {
        int left = 0, right = arr.length - 1;
        int leftMax = 0, rightMax = 0;
        int sum = 0;
        while (left < right) {
            leftMax = Math.max(leftMax, arr[left]);
            rightMax = Math.max(rightMax, arr[right]);
            if (leftMax < rightMax) {
                sum += leftMax - arr[left];    // 左边是短板，位置 left 的水已确定
                left++;
            } else {
                sum += rightMax - arr[right];  // 右边是短板（或打平）
                right--;
            }
        }
        return sum;
    }
}
