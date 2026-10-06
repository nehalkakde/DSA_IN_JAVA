# Infinite Array Search

Search for a target in a sorted array that is treated as conceptually infinite.

## Idea

Start with a small window and keep doubling its size until the target value is within the search range. Then apply binary search on that range.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26, 28, 30, 35, 36, 37, 39, 40};
int target = 28;
```

This approach avoids needing the full array length in advance.
