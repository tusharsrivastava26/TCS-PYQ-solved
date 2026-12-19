# Perfect Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **perfect number** is a **positive integer** that is equal to the sum of its **positive divisors**, excluding the number itself. A **divisor** of an integer `x` is an integer that can divide `x` evenly.

Given an integer `n`, return `true` *if* `n` *is a perfect number, otherwise return* `false`.

 

Original
Java
 **Example 1:** 

```
Input: num = 28
Output: true
Explanation: 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.

```

 **Example 2:** 

```
Input: num = 7
Output: false

```

 

 **Constraints:** 

- `1 <= num <= 108`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 96.30%)  
**Memory:** 41.6 MB (beats 37.41%)  
**Submitted:** 2026-12-19T13:35:10.500Z  

```java
class Solution {
    public boolean checkPerfectNumber(int num) {
        // Proper divisors must be strictly less than num, so 1 and any non-positive number cannot be perfect.
        if (num <= 1) {
            return false;
        }

        // Start with 1 because 1 divides every integer > 1, and num itself is not a proper divisor.
        int sum = 1;

        // Every factor pair has at least one factor <= sqrt(num), so checking i * i <= num visits all pairs.
        for (int i = 2; i * i <= num; i++) {
            // If i divides num evenly, i is a proper divisor.
            if (num % i == 0) {
                sum += i;

                // Its matching factor partner in the pair is num / i.
                int pair = num / i;

                // Avoid double-counting when both factors are equal (e.g., 15 * 15 = 225).
                if (pair != i) {
                    sum += pair;
                }
            }
        }

        // A number is perfect if the sum of its proper divisors equals the number itself.
        return sum == num;
    }
}

/*
 * Interview Explanation:
 * 1. Problem & Edge Case:
 *    A perfect number equals the sum of its proper divisors (positive divisors excluding the number itself).
 *    If num <= 1, there are no valid proper divisors that can sum to num, so I return false right away.
 *
 * 2. Core Optimization (Divisor Pairs up to sqrt(num)):
 *    A naive loop up to num or num / 2 takes O(n) time. Instead, divisors always come in pairs
 *    (i and num / i). Both factors in a pair cannot be strictly greater than sqrt(num) because their
 *    product would exceed num. By iterating only while i * i <= num, I find every divisor pair early.
 *
 * 3. Handling Pairs & Duplicates:
 *    I initialize sum = 1 since 1 is a proper divisor for any num > 1. For each divisor i starting at 2
 *    where num % i == 0, I add i and its partner num / i. Checking `if (pair != i)` prevents adding the
 *    same divisor twice when num is a perfect square.
 *
 * 4. Complexity:
 *    - Time Complexity: O(sqrt(n)), because the loop runs until i * i exceeds num.
 *    - Space Complexity: O(1), using only a few integer variables.
 */
```

---

[View on LeetCode](https://leetcode.com/problems/perfect-number/)