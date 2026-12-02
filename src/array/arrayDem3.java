package array;

public class arrayDem3 {
    public static void main(String[] args) {
        int arr [] = {33,5,22,44,55};
        int i = arr[0];
        for(int j = 1;j < arr.length;j++){
            if(arr[j] > i){
                i = arr[j];
            }
        }
        System.out.println("最大值是"+i);
    }
}
