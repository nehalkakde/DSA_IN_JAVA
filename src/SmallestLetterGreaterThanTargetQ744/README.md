# Smallest Letter Greater Than Target

Return the smallest letter in a sorted array of letters that is strictly greater than the target.

## Idea

Use binary search to find the first character that is greater than the target. When the search ends, wrap around to the start of the array.

## Time Complexity

- Time: O(log n)
- Space: O(1)

## Example

```java
char[] arr = {'c', 'f', 'i', 'k'};
char target = 'l';
```

The answer is the letter immediately after the target in cyclic order.
