public class InfiniteArray {
    //Find position of an element in a sorted array of infinite numbers.
    static void main(String[] args) {
        int[] arr = {-1,0,1,2,3,11,23,25,26,28,30,35,36,37,39,40};
        int target = 28;
        System.out.println(ans(arr,target));

    }
    static int ans(int[] arr,int target){
        //first find the range
        //first start with box of size of 2
        int start = 0;
        int end = 1;
        while(target > arr[end]){
            int newStart = end + 1;
            end = end + (end - start + 1)*2 ;
            start = newStart;
        }
        return binarySearch(arr,target,start,end);
    }
    public static int binarySearch(int[] arr,int target,int start,int end){
        start = 0;
        end = arr.length - 1;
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
        return -1;
    }
}
