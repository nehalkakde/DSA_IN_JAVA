# Binary Search

Find the index of a target value in a sorted array using binary search.

## Idea

Keep two pointers, `start` and `end`, and repeatedly check the middle element. If the middle element is smaller than the target, move the left pointer right. If it is larger, move the right pointer left.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26};
int target = 0;
```

The result is the index of the target value if found, otherwise `-1`.
