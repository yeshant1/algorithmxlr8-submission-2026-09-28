<p align="center"><img src="https://algorithmxlr8.io/logo-mark.png" width="56" alt="AlgorithmXlr8.io logo" /></p>
<h3 align="center">AlgorithmXlr8.io</h3>
<p align="center"><sub>Solved and synced automatically from <a href="https://algorithmxlr8.io">AlgorithmXlr8.io</a></sub></p>

---

# Full Pyramid

**Difficulty:** `Easy`

## Problem

Given a non-negative integer n, print a full (centered) pyramid of stars with n rows.

Row i (counting from 1 at the top) consists of exactly n - i space characters followed by exactly 2 * i - 1 star characters (*). So the top row has a single star, every following row has two more stars than the row above it, and the last row has 2 * n - 1 stars and no leading spaces. Each row is centered above the bottom row.

Do not print any spaces after the last star of a row. Rows are separated by newline characters.

If n is 0 the pyramid is empty and nothing is printed.

Input format: a single integer n.

Output format: print n lines. Line i contains n - i spaces followed by 2 * i - 1 stars, with no trailing spaces. Print nothing when n is 0.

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
```

**Explanation:** Row 1 has 3 spaces and 1 star, row 2 has 2 spaces and 3 stars, row 3 has 1 space and 5 stars, and row 4 has no spaces and 7 stars.

### Example 2

**Input**
```
n = 2
```
**Output**
```
 *
***
```

**Explanation:** Row 1 has 1 space and 1 star. Row 2 has no spaces and 3 stars.

### Example 3

**Input**
```
n = 1
```
**Output**
```
*
```

**Explanation:** A single row with no spaces and 1 star.

---

Solved on [AlgorithmXlr8.io](https://algorithmxlr8.io/solve-dsa/full-pyramid).