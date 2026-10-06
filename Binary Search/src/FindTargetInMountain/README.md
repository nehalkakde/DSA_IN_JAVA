# Find Target in a Mountain Array

Search for a target value in a mountain-shaped array by first finding the peak and then performing binary search on the left and right slopes.

## Idea

1. Find the index of the peak.
2. Run binary search on the left side in ascending order.
3. If not found, run binary search on the right side in descending order.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26, 28, 30, 35, 36, 37, 39, 40, 22, 20, 10, 5, 4};
int target = 22;
```

This works because the array has one peak and is sorted on both sides.
