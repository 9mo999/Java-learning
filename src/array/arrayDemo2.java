package array;
import java.util.Scanner;
public class arrayDemo2 {
    public static void main(String[] args){
        int arr[] = {33, 5, 22, 44, 55, 33};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = sc.nextInt();
        boolean a = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                System.out.println("找到了" + num + "在数组中的索引是" + i);
                a = true;
                break;
            }
        }
        if(!a)System.out.println("没有找到" + num);
    }
}
