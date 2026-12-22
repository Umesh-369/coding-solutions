# Skibidus and Amog'u

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) ![Rating](https://img.shields.io/badge/Rating-*800-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%201003%20(Div.%204)-orange)

## Problem

A. Skibidus and Amog'u
 **time limit per test:** 1 second
 **memory limit per test:** 256 megabytes

Skibidus lands on a foreign planet, where the local Amog tribe speaks the Amog'u language. In Amog'u, there are two forms of nouns, which are singular and plural.

Given that the root of the noun is transcribed as $S$, the two forms are transcribed as:

- Singular: $S$ $+$ "us"
- Plural: $S$ $+$ "i"

Here, $+$ denotes string concatenation. For example, abc $+$ def $=$ abcdef.

For example, when $S$ is transcribed as "amog", then the singular form is transcribed as "amogus", and the plural form is transcribed as "amogi". Do note that Amog'u nouns can have an empty root — in specific, "us" is the singular form of "i" (which, on an unrelated note, means "imposter" and "imposters" respectively).

Given a transcribed Amog'u noun in singular form, please convert it to the transcription of the corresponding plural noun.

Input

Each test contains multiple test cases. The first line contains the number of test cases $t$ ($1 \le t \le 100$). The description of the test cases follows.

The only line of each test case contains a string $W$, which is a transcribed Amog'u noun in singular form. It is guaranteed that $W$ consists of only lowercase English letters, has a length of at most $10$, and ends with "us".

Output

For each test case, output the transcription of the corresponding plural noun on a separate line.

Example
input
```
9
us
sus
fungus
cactus
sussus
amogus
chungus
ntarsus
skibidus
```
output
```
i
si
fungi
cacti
sussi
amogi
chungi
ntarsi
skibidi

```

## Solution

**Language:** Java  
**Runtime:** 171 ms  
**Memory:** 600 KB  
**Submitted:** 2026-12-22T08:42:58.537Z  

```java
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int t=s.nextInt();
        while(t-->0){
           String str=s.next();
           StringBuilder sb=new StringBuilder(str);
           int n=str.length();
           if(sb.charAt(n-2)=='u' && sb.charAt(n-1)=='s'){
               sb.setCharAt(n-2,'i');
               sb.deleteCharAt(n-1);
           }
           System.out.println(sb.toString());
        }
    }
}
```

---

[View on Codeforces](https://codeforces.com/contest/2065/my)