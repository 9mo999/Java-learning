package array;

public class arrayDemo13 {
    public static void main(String[] args) {
        int nums[] = {1,6,4,7,8,12,9};
        int target = 13;
        int a[] = new int[101];
        boolean b = false;
        for(int i = 0;i < nums.length;i++) {
            int z = target - nums[i];
            if(z >= 0 && a[z] != 0 && z <= 100) {
                for(int j = 0;j < i;j++) {
                    if(nums[j] == z) {
                        System.out.println(i + " " + j);
                        b = true;
                    }
                }
            }
            a[nums[i]]++;
        }
        if(!b) {
            System.out.println("没找到");
        }
    }
}
