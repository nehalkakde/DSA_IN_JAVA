public class FirstAndLastPosition {

    public static void main(String[] args) {

        int[] arr = {-1, 1, 1, 1, 3, 11, 23, 25, 26};
        int target = 1;

        int[] ans = search(arr, target);

        System.out.println("First position: " + ans[0]);
        System.out.println("Last position: " + ans[1]);
    }

    static int[] search(int[] arr, int target) {

        int[] ans = {-1, -1};

        // Find first position
        ans[0] = binarySearch(arr, target, true);

        // Find last position
        ans[1] = binarySearch(arr, target, false);

        return ans;
    }

    public static int binarySearch(int[] arr, int target, boolean findFirst) {

        int start = 0;
        int end = arr.length - 1;
        int ans = -1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] < target) {
                start = mid + 1;

            } else if (arr[mid] > target) {
                end = mid - 1;

            } else {
                // Target found
                ans = mid;

                if (findFirst) {
                    // Search towards left
                    end = mid - 1;
                } else {
                    // Search towards right
                    start = mid + 1;
                }
            }
        }

        return ans;
    }
}