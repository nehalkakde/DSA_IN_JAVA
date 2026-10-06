public class MaxMinIn2DArray {
    static void main(String[] args) {
        int[][] arr = new int[][]{
                {1,2,3},
                {4,15,6},
                {7,8,9}
        };
        int max = maxSearch(arr);
        System.out.println("Maximum number is " + max);
        int min = minSearch(arr);
        System.out.println("Minimum number is " + min);
    }
    static int maxSearch(int[][] arr){
        int max = Integer.MIN_VALUE;
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(max<arr[row][col]){
                    max = arr[row][col];
                }
            }

        }
        return max;
    }
    static int minSearch(int[][] arr) {
        int min = Integer.MAX_VALUE;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (min > arr[row][col]) {
                    min = arr[row][col];
                }
            }

        }
        return min;
    }
}
