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
**Runtime:** 2122 ms (beats 32.52%)  
**Memory:** 41.6 MB (beats 37.41%)  
**Submitted:** 2026-12-19T13:08:25.011Z  

```java
class Solution {
    public boolean checkPerfectNumber(int num) {
        int n=num;
        int s=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            {
                s=s+i;
            }
        }
        return s==num;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/perfect-number/)