<p align="center"><img src="https://algorithmxlr8.io/logo-mark.png" width="56" alt="AlgorithmXlr8.io logo" /></p>
<h3 align="center">AlgorithmXlr8.io</h3>
<p align="center"><sub>Solved and synced automatically from <a href="https://algorithmxlr8.io">AlgorithmXlr8.io</a></sub></p>

---

# Hollow Square Pattern

**Difficulty:** `Easy`

## Problem

Given a non-negative integer n, print an n x n hollow square made of stars (*) and spaces.

Number the rows and columns from 1 to n. The cell in row i and column j is:
- a star if it lies on the border, that is if i is 1 or n, or j is 1 or n,
- a space otherwise.

The first and last rows are therefore n stars each, and every row in between is a star, n - 2 spaces and a star. Every row is exactly n characters wide and ends with a star, so no row has trailing spaces. When n is 1 or 2 there is no interior, so every cell is a star.

If n is 0 nothing is printed.

Input format: a single integer n.

Output format: print the n rows of the square from top to bottom, one row per line.

## Examples

### Example 1

**Input**
```
n = 5
```
**Output**
```
*****
*   *
*   *
*   *
*****
```

**Explanation:** Rows 1 and 5 are 5 stars. Rows 2, 3 and 4 are a star, 3 spaces and a star, because only their first and last cells are on the border.

### Example 2

**Input**
```
n = 1
```
**Output**
```
*
```

**Explanation:** The single cell is on the border, so it is a star.

### Example 3

**Input**
```
n = 2
```
**Output**
```
**
**
```

**Explanation:** Every cell of a 2 x 2 square is on the border, so both rows are "**".

---

Solved on [AlgorithmXlr8.io](https://algorithmxlr8.io/solve-dsa/hollow-square-pattern).