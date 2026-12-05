package array;

public class arrayDemo12 {
    public static void main(String[] args) {
        int nums[] = {1,6,4,7,8,12,9};
        int target = 13;
        int a[] = new int[101];
        int b = 0;
        for(int i = 0;i < a.length;i++) {
            a[i] = -1;
        }
        for(int i = 0;i < nums.length;i++) {
           int z = target - nums[i];
           if(z >= 0 && a[z] != -1 && z <= 100) {
               if(z == nums[i]) {
                   System.out.println(i + " " + a[z]);
                   b++;
               }
           }
           a[nums[i]] = i;
        }
        if(b == 0) {
            System.out.println("没找到");
        }
    }
}
