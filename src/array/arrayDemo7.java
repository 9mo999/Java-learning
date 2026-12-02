package array;

public class arrayDemo7 {
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,2,3,3,3,3,4,4,4,4,4};
        int a = 0;
        int b = 0;
        while(a < arr.length){
            if(arr[a] != arr[b]){
                b++;
                arr[b] = arr[a];
            }
            a++;
        }
        for(int i = 0; i <= b; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
