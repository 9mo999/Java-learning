package array;
import java.util.Random;


public class arrayDemo5 {
    public static void main(String[] args) {
        int arr[] = new int[10];
        Random r = new Random();
        for(int i = 0;i < arr.length;){
            int a = 0;
            int num = r.nextInt(100)+1;
            for(int j = 0;j < arr.length;j++){
                if(num == arr[j]){
                    a++;
                    break;
                }
            }
            if(a == 0){
                arr[i] = num;
                i++;
            }
        }for(int i = 0;i < arr.length;i++) System.out.print(arr[i]+" ");
        System.out.println();
    }
}
