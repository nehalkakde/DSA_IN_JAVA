public class SearchInSortedMatrix {

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int target = 11;

        int[] ans = search(matrix, target);

        System.out.println(
                "Target found at: [" + ans[0] + ", " + ans[1] + "]"
        );
    }

    public static int[] binarySearch(
            int[][] matrix,
            int target,
            int row,
            int startCol,
            int endCol) {

        while (startCol <= endCol) {

            // Correct mid calculation
            int mid = startCol + (endCol - startCol) / 2;

            if (matrix[row][mid] < target) {

                startCol = mid + 1;

            } else if (matrix[row][mid] > target) {

                endCol = mid - 1;

            } else {

                return new int[]{row, mid};
            }
        }

        return new int[]{-1, -1};
    }

    static int[] search(int[][] sortedMatrix, int target) {

        int row = sortedMatrix.length;
        int col = sortedMatrix[0].length;

        // If there is only one row
        if (row == 1) {
            return binarySearch(
                    sortedMatrix,
                    target,
                    0,
                    0,
                    col - 1
            );
        }

        int startRow = 0;
        int endRow = sortedMatrix.length - 1;

        int cMid = col / 2;

        // Eliminating unwanted rows
        while (startRow < (endRow - 1)) {

            int rMid = startRow + (endRow - startRow) / 2;

            if (sortedMatrix[rMid][cMid] == target) {

                return new int[]{rMid, cMid};

            } else if (sortedMatrix[rMid][cMid] < target) {

                startRow = rMid;

            } else {

                endRow = rMid;
            }
        }

        // Now we have only two possible rows:
        // startRow and endRow

        // Check middle column of first row
        if (sortedMatrix[startRow][cMid] == target) {
            return new int[]{startRow, cMid};
        }

        // Check middle column of second row
        if (sortedMatrix[endRow][cMid] == target) {
            return new int[]{endRow, cMid};
        }

        // Search in 1st half of first row
        if (target <= sortedMatrix[startRow][cMid - 1]) {

            return binarySearch(
                    sortedMatrix,
                    target,
                    startRow,
                    0,
                    cMid - 1
            );
        }

        // Search in 2nd half of first row
        if (target >= sortedMatrix[startRow][cMid + 1]
                && target <= sortedMatrix[startRow][col - 1]) {

            return binarySearch(
                    sortedMatrix,
                    target,
                    startRow,
                    cMid + 1,
                    col - 1
            );
        }

        // Search in 3rd half / first half of second row
        if (target <= sortedMatrix[endRow][cMid - 1]) {

            return binarySearch(
                    sortedMatrix,
                    target,
                    endRow,
                    0,
                    cMid - 1
            );
        }

        // Search in 4th half / second half of second row
        return binarySearch(
                sortedMatrix,
                target,
                endRow,
                cMid + 1,
                col - 1
        );
    }
}