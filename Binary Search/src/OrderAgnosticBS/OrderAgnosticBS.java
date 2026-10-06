public class OrderAgnosticBS {
    static void main(String[] args) {

        int[] arr = {88,85,82,45,35,30,25,23,22,20,15,10};
        int target = 20;
        int ans = agnosticBinarySearch(arr,target);
        System.out.println(ans);
    }
    public static int agnosticBinarySearch ( int[] arr, int target){
        boolean isAsc = arr[0]<arr[arr.length-1];
             int start = 0;
            int end = arr.length - 1;
            while (start <= end) {
                int mid = start + (end - start) / 2;
                if (arr[mid]==target){
                    return mid;
                }if(isAsc) {
                  if (arr[mid] < target) {
                        start = mid + 1;
                    } else if (arr[mid] > target) {
                        end = mid - 1;
                    }
                }else{
                    if (arr[mid] > target) {
                        start = mid + 1;
                    } else if (arr[mid] < target) {
                        end = mid - 1;
                    }
                }

                }
                return -1;
            }
        }

