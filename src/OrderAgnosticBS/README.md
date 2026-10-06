# Order-Agnostic Binary Search

Search for a target in a sorted array when the array may be ascending or descending.

## Idea

Determine whether the array is sorted in ascending or descending order, then choose the correct comparison logic for the middle element.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {88, 85, 82, 45, 35, 30, 25, 23, 22, 20, 15, 10};
int target = 20;
```

The code adapts to the array order automatically.
