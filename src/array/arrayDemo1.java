package array;
import java.util.Scanner;

public class arrayDemo1 {
    public static void main(String[] args) {
        int agearr[] = new int[]{18, 20, 19, 21, 20};
        int agearr1[] = {18, 20, 19, 21, 20};
        double heightarr[] = new double[]{1.75, 1.80, 1.70, 1.90, 1.85};
        double heightarr1[] = {1.75, 1.80, 1.70, 1.90, 1.85};
        String namearr[] = new String[]{"Alice", "Bob", "Charlie", "David", "Eve"};
        String namearr1[] = {"Alice", "Bob", "Charlie", "David", "Eve"};
        int num = agearr[1];
        System.out.println(num);
        System.out.println(agearr[1]);
        for (int i = 0;i < heightarr.length;i++) {
            System.out.println(heightarr[i]);
        }
        int arr[] = new int[5];
        for (int i =0;i <arr.length;i++){
            System.out.println("请输入一个整数");
            Scanner sc = new Scanner(System.in);
            arr[i] = sc.nextInt();
        }
        for (int i =0;i <arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
