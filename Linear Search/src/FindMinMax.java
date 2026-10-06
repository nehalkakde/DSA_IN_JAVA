public class FindMinMax {
    static void main(String[] args) {
        int [] arr = {1,3,15,7,9,114,54,67,25,36,95};
        int min = min(arr);
        System.out.println(min);
        int max = max(arr);
        System.out.println(max);
    }
    static int min(int[] arr){
        int min = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min =arr[i];
            }
        }
        return min;
    }
    static int max(int[] arr){
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max =arr[i];
            }
        }
        return max;
    }
}
