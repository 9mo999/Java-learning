package array;

public class arrayDemo10 {
    public static void main(String[] args) {
        // 有序数组，否则无法使用双指针法
        int nums[] = {1, 4, 6, 7, 8, 9, 12};
        int target = 13;
        int a = 0;
        int b = nums.length - 1;
        while (a < b) {
            if (nums[a] + nums[b] == target) {
                System.out.println(a + " " + b);
                break;
            } else if (nums[a] + nums[b] < target) {
                a++;
            } else {
                b--;
            }
        }
    }
}
