# Search in a Sorted Matrix

Search for a target in a sorted matrix using a binary-search-based elimination strategy.

## Idea

Reduce the search space by identifying the row containing the target and then searching that row with standard binary search.

## Time Complexity

- Time: O(log n + log m)
- Space: O(1)

## Example

```java
int[][] matrix = {
    {1, 2, 3, 4},
    {5, 6, 7, 8},
    {9, 10, 11, 12},
    {13, 14, 15, 16}
};
```

This is useful when the matrix is sorted row-wise and column-wise.
