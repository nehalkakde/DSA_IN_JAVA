# Ceiling of a Number

Find the smallest element in the array that is greater than or equal to the target.

## Idea

Use standard binary search but keep the last valid candidate as `start`, since the search may end without finding an exact match.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26};
int target = 12;
```

The answer is the first value that is greater than or equal to the target.
