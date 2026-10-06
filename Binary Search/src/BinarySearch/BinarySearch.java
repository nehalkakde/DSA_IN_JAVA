public class BinarySearch{
 static void main(String[] args) {
  int[] arr = {-1,0,1,2,3,11,23,25,26};
  int target = 0;
  int ans = binarySearch(arr,target);
  System.out.println(ans);
 }
 public static int binarySearch(int[] arr,int target){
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
  return -1;
 }
}