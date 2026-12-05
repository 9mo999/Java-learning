package array;

public class arrayDemo11 {
    public static void main(String[] args) {
        boolean seen[] = new boolean[101];
        int nums[] = {1,6,4,7,8,12,9};
        int target = 13;
        int b = 0;
        for(int i = 0;i < nums.length;i++) {
            int z = target - nums[i];
            if (z >= 0 && seen[z] && z <= 100) {
               for(int j = 0;j < i;j++) {
                   if(nums[j] == z) {
                       System.out.println(i + " " + j);
                       b++;
                       return;
                   }
               }
            }
            seen[nums[i]] = true;
        }
        if(b == 0) {
            System.out.println("没找到");
        }
    }
}
