# Longest Valid Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string containing just the characters `'('` and `')'`, return *the length of the longest valid (well-formed) parentheses **substring*.

 

Original
Java
 **Example 1:** 

```
Input: s = "(()"
Output: 2
Explanation: The longest valid parentheses substring is "()".

```

 **Example 2:** 

```
Input: s = ")()())"
Output: 4
Explanation: The longest valid parentheses substring is "()()".

```

 **Example 3:** 

```
Input: s = ""
Output: 0

```

 

 **Constraints:** 

- `0 <= s.length <= 3 * 104`
- `s[i]` is `'('`, or `')'`.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 15.95%)  
**Memory:** 46.5 MB (beats 50.15%)  
**Submitted:** 2026-12-18T13:52:26.463Z  

```java
class Solution {
    public int longestValidParentheses(String s) {
      int n=s.length();
      Stack<Integer> st=new Stack<>();
      int maxlen=0;
      st.push(-1);
      for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        if(ch=='(')st.push(i);
        else{
            st.pop();
            if(st.isEmpty())st.push(i);

            else{
                maxlen=Math.max(maxlen,i-st.peek());
            }
        }
      }     
      return maxlen;   
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-valid-parentheses/)