public class FloorOfNumber {
    static void main(String[] args) {


        int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26};
        int target = 12;
        int ans = floorOfNumber(arr, target);
        System.out.println("At index :"+ans);
        System.out.println("Element is :"+arr[ans]);
    }
    public static int floorOfNumber(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if (arr[mid]<target){
                start = mid + 1;
            } else if (arr[mid]>target) {
                end = mid - 1;
            }else {
                return mid;
            }
        }
        return end;
    }
}
