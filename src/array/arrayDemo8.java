package array;

public class arrayDemo8 {
    public static void main(String[] args) {
        int nums[] = {1, 6, 4, 7, 8, 12, 9};
        int target = 13;
        boolean flag = false;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length && !flag; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println(i + " " + j);
                    flag = true;
                    break;
                }
            }
        }
    }
}

