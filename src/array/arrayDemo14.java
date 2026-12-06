package array;

public class arrayDemo14 {
    public static void main(String[] args) {
        int nums[] = {1, 4, 6, 7, 8, 9, 12};
        int target = 13;
        int b = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                System.out.println(i);
                b++;
                return;
            }
        }
        if (b == 0) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] >= target) {
                    System.out.println(j);
                    return;
                } else System.out.println(nums.length);
                return;
            }
        }
    }
}
