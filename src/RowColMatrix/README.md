# Search in a Row-Column Sorted Matrix

Search for a target in a matrix where each row and column are sorted in increasing order.

## Idea

Start from the top-right corner. If the current cell is smaller than the target, move downward. If it is larger, move left.

## Time Complexity

- Time: O(m + n)
- Space: O(1)

## Example

```java
int[][] matrix = {
    {10, 20, 30, 40},
    {15, 25, 35, 45},
    {28, 29, 37, 49},
    {33, 34, 38, 50}
};
```

This strategy uses the sorted properties of the matrix to eliminate rows or columns quickly.
