# Peak Index in a Mountain Array

Find the index of the peak element in a mountain array.

## Idea

Use binary search by comparing the middle element with its right neighbor. If the middle element is greater than the next one, the peak lies to the left; otherwise it lies to the right.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26, 28, 30, 35, 36, 37, 39, 40, 22, 20, 10, 5, 4};
```

The returned index is the position of the highest value in the mountain.
