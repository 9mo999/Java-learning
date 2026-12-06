package array;

public class arrayDemo9 {
    public static void main(String[] args) {
        int nums[] = {1, 6, 4, 7, 8, 12, 9};
        int target = 13;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println(i + " " + j);
                }
            }
        }
    }
}
