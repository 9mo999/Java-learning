package toolclacctest;

public class ArrayUitl {
    private ArrayUitl() {
    }

    public static String printArr(int[] arr) {
//        System.out.print("[");
//        for(int i=0;i<arr.length;i++){
//            if(i==arr.length-1)
//                System.out.println(arr[i]+"]");
//            else
//                System.out.print(arr[i]+",");
//        }
        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1)
                result += arr[i] + "]";
            else
                result += arr[i] + ",";
        }
        return result;
    }

    public static double getAverage(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return (double) sum / arr.length;
    }
}
