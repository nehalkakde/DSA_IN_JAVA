public class EvenNumberOfDigits {
    static void main(String[] args) {
        int[] arr = {1, 12, 4523, 14, -15, 116, 17, 8, 129};
        int result = numOfEven(arr);
        System.out.println(result);
    }

    static int numOfEven(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (even(num)) {
                count++;
            }
        }
        return count;
    }

    static boolean even(int num) {
        int count = 0;
        while (num != 0) {
            if (num <0) num = num*-1;
            num /= 10;
            count++;
            }
        return count % 2 == 0;
        }
    }

