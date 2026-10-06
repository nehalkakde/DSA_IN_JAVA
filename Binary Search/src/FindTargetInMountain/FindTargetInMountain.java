public class FindTargetInMountain {

    public static void main(String[] args) {

        int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26, 28,
                30, 35, 36, 37, 39, 40, 22, 20, 10, 5, 4};

        int target = 22;

        int peak = peakIndexInMountainArray(arr);

        int firstTry = agnosticBinarySearch(arr, target, 0, peak);

        if (firstTry == -1) {

            int secondTry = agnosticBinarySearch(
                    arr,
                    target,
                    peak + 1,
                    arr.length - 1
            );

            System.out.println(secondTry);

        } else {

            System.out.println(firstTry);
        }
    }

    static int peakIndexInMountainArray(int[] arr) {

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] > arr[mid + 1]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }

    public static int agnosticBinarySearch(
            int[] arr,
            int target,
            int start,
            int end) {

        // Determine order of the CURRENT search range
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) {

                // Ascending order
                if (arr[mid] < target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }

            } else {

                // Descending order
                if (arr[mid] > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }
}