# Floor of a Number

Find the greatest element in the array that is less than or equal to the target.

## Idea

Binary search is used to narrow the range. If the middle element is less than the target, move the left pointer. If it is greater, move the right pointer. The final value is stored in the right pointer.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
int[] arr = {-1, 0, 1, 2, 3, 11, 23, 25, 26};
int target = 12;
```

The result is the largest value that does not exceed the target.
