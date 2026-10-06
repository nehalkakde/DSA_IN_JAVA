public class PeakInMountainOfArray {
    static void main(String[] args) {
        int[] arr ={-1,0,1,2,3,11,23,25,26,28,30,35,36,37,39,40,22,20,10,5,4};
        int ans = peakIndexInMountainArray(arr);
        System.out.println(ans);
    }
    static int peakIndexInMountainArray(int arr[]){
        int start = 0 ;
        int end =  arr.length - 1 ;
        while(start < end){
            int mid = start + (end - start)/2;
            if(arr[mid] > arr[mid+1]){
                end = mid;
            }else {
                start = mid + 1;
            }
        }
        return start;
    }
}
