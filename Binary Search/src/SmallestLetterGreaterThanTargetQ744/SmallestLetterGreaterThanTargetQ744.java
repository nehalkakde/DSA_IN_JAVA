public class SmallestLetterGreaterThanTargetQ744 {

    public static void main(String[] args) {

        char[] arr = {'c', 'f', 'i', 'k'};
        char target = 'l';

        int ans = ceilingOfNumber(arr, target);

        System.out.println("At index: " + ans);
        System.out.println("Element is: " + arr[ans]);
    }

    public static int ceilingOfNumber(char[] arr, char target) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start % arr.length;
    }
}