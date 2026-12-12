package test;

public class test1 {
    public static void main(String[] args) {
        int[] arr = {2,2,11,4,6,3,8,8,0};
        int val = 2;
        int slow = 0;
        int fast = 0;
        while (fast < arr.length) {
            if (arr[fast] != val) {
                arr[slow] = arr[fast];
                slow++;
            }
            fast++;
        }
        for (int i = 0; i < slow; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("剩余元素个数为："+slow);
    }
}
