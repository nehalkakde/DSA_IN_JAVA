public class SearchInRange {
    static void main(String[] args) {
        int[] arr = {1,3,15,7,9,114,54,67,25,36,95};
        int target = 9;
        int start = 2;
        int end = arr.length-1;
        int result = search(arr,target,start,end);
        System.out.println(result);
    }
    static int search(int[] arr,int target,int start,int end){
        if(start>end){
            return -1;
        }
        for(int i=start;i<=end;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
