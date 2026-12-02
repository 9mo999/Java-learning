package array;
import java.util.Random;

public class arrayDemo6 {
    public static void main(String[] args) {
        Random r = new Random();
        int arr[] = new int[10];
        int i = 0;
        while(i < arr.length){
            int num = r.nextInt(101);
            boolean flag = false;
            for(int j = 0; j < i; j++){
                if(num == arr[j]){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                arr[i] = num;
                i++;
            }
        }
        for(int j = 0; j < arr.length; j++){
            System.out.print(arr[j] + " ");
        }
    }
}
