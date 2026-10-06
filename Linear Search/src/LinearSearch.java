  public class LinearSearch{
    public static void main(String[] args) {
        int[] arr = {1, 25, 4, 8, 7, 14, 15, 16};
        int target = 14;
        int result = ans(arr, target);
        System.out.println(result);
    }
    static int ans(int[] arr,int target){
        if(arr.length==0){
            return -1;
        }
        for (int index = 0; index < arr.length ; index++) {
            int element = arr[index];
            if(element == target){
                return index;
            }
        }
        return -1;
      }
  }