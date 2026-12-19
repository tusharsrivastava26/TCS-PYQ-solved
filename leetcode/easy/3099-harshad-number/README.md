# Harshad Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

An integer divisible by the **sum** of its digits is said to be a **Harshad** number. You are given an integer `x`. Return *the sum of the digits* of `x` if `x` is a **Harshad** number, otherwise, return `-1` *.* 

 

Original
Java
 **Example 1:** 

 **Input:** x = 18

 **Output:** 9

 **Explanation:** 

The sum of digits of `x` is `9`. `18` is divisible by `9`. So `18` is a Harshad number and the answer is `9`.

 **Example 2:** 

 **Input:** x = 23

 **Output:** -1

 **Explanation:** 

The sum of digits of `x` is `5`. `23` is not divisible by `5`. So `23` is not a Harshad number and the answer is `-1`.

 

 **Constraints:** 

- `1 <= x <= 100`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.6 MB (beats 55.59%)  
**Submitted:** 2026-12-19T13:52:47.935Z  

```java
class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int n=x;
        int s=0;
        while(n>0)
        {
            s=s+(n%10);
            n=n/10;
        }
        if(x%s==0)
        return s;
        else
        return -1;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/harshad-number/)