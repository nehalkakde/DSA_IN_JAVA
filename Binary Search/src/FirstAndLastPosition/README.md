# First and Last Position of a Target

Find the first and last index where a target value appears in a sorted array.

## Idea

Run binary search twice:

- Once to find the first valid index by continuing left when a match is found.
- Once to find the last valid index by continuing right when a match is found.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 1, 1, 1, 3, 11, 23, 25, 26};
int target = 1;
```

The program returns both the first and last matching positions.
