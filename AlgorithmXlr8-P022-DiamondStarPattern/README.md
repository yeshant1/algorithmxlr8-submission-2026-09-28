<p align="center"><img src="https://algorithmxlr8.io/logo-mark.png" width="56" alt="AlgorithmXlr8.io logo" /></p>
<h3 align="center">AlgorithmXlr8.io</h3>
<p align="center"><sub>Solved and synced automatically from <a href="https://algorithmxlr8.io">AlgorithmXlr8.io</a></sub></p>

---

# Diamond Star Pattern

**Difficulty:** `Easy`

## Problem

Given a non-negative integer n, print a solid diamond made of star characters (*).

The diamond has 2 * n - 1 rows, numbered i = 1 to 2 * n - 1 from top to bottom. For row i let m = min(i, 2 * n - i), which is how far the row is from the nearer tip counting the tip row as 1. Row i consists of n - m spaces followed by 2 * m - 1 stars.

So the rows grow from 1 star at the top tip to 2 * n - 1 stars in the middle row (row n, with no leading spaces), and then shrink back to 1 star at the bottom tip. The pattern is symmetric both left to right and top to bottom.

Rules:
- Do not print any spaces after the last star of a row.
- If n is 0 the diamond has no rows, so print nothing.

Input format: a single line with the integer n.

Output format: print the 2 * n - 1 rows of the diamond, one per line, each with its leading spaces and stars as described.

## Examples

### Example 1

**Input**
```
n = 4
```
**Output**
```
   *
  ***
 *****
*******
 *****
  ***
   *
```

**Explanation:** There are 2 * 4 - 1 = 7 rows. Row 1 has m = 1, so 3 spaces and 1 star. Row 4 is the middle with m = 4, so 0 spaces and 7 stars. Rows 5 to 7 mirror rows 3 to 1.

### Example 2

**Input**
```
n = 2
```
**Output**
```
 *
***
 *
```

**Explanation:** There are 3 rows: 1 space and 1 star, then 3 stars, then 1 space and 1 star.

### Example 3

**Input**
```
n = 1
```
**Output**
```
*
```

**Explanation:** A diamond of size 1 is a single row with one star.

---

Solved on [AlgorithmXlr8.io](https://algorithmxlr8.io/solve-dsa/diamond-star-pattern).