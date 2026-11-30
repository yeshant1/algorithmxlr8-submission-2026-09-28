<p align="center"><img src="https://algorithmxlr8.io/logo-mark.png" width="56" alt="AlgorithmXlr8.io logo" /></p>
<h3 align="center">AlgorithmXlr8.io</h3>
<p align="center"><sub>Solved and synced automatically from <a href="https://algorithmxlr8.io">AlgorithmXlr8.io</a></sub></p>

---

# Hollow Pyramid Pattern

**Difficulty:** `Easy`

## Problem

Given a non-negative integer n, print a centered hollow pyramid made of stars (*) and spaces.

The pyramid has n rows. Row i (1-indexed, from top to bottom) consists of n - i leading spaces followed by a region of width 2*i - 1, where:
- for every row except the last one, only the first and the last positions of the region are stars and every position between them is a space (a region of width 1 is a single star),
- the last row (the base, i = n) is completely filled with 2*n - 1 stars.

So the two slanted sides of the pyramid are drawn with single stars, the inside is empty, and the base is solid. Nothing is printed after the last star of a row, so no row has trailing spaces. When n is 1 the only row is the base, a single star.

If n is 0 nothing is printed.

Input format: a single integer n.

Output format: print the n rows of the pyramid from top to bottom, one row per line.

## Examples

### Example 1

**Input**
```
n = 5
```
**Output**
```
    *
   * *
  *   *
 *     *
*********
```

**Explanation:** Row 1 is 4 spaces and one star. Rows 2, 3 and 4 have 3, 2 and 1 leading spaces and hollow regions of width 3, 5 and 7 (only their two edges are stars). Row 5 is the base: 9 stars with no leading space.

### Example 2

**Input**
```
n = 1
```
**Output**
```
*
```

**Explanation:** The only row is the base, which is one star.

### Example 3

**Input**
```
n = 2
```
**Output**
```
 *
***
```

**Explanation:** Row 1 is one space and a single star. Row 2 is the solid base of 3 stars.

---

Solved on [AlgorithmXlr8.io](https://algorithmxlr8.io/solve-dsa/hollow-pyramid-pattern).