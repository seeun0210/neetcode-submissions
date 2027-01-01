# 1768. Merge Strings Alternately

- 플랫폼: LeetCode
- 난이도: Easy
- 문제: https://leetcode.com/problems/merge-strings-alternately

## 문제 설명

You are given two strings `word1` and `word2`. Merge the strings by adding letters in alternating order, starting with `word1`. If a string is longer than the other, append the additional letters onto the end of the merged string.

Return <em>the merged string.</em>

<strong>Example 1:</strong>

```
Input: word1 = "abc", word2 = "pqr"
Output: "apbqcr"
Explanation: The merged string will be merged as so:
word1:  a   b   c
word2:    p   q   r
merged: a p b q c r
```

<strong>Example 2:</strong>

```
Input: word1 = "ab", word2 = "pqrs"
Output: "apbqrs"
Explanation: Notice that as word2 is longer, "rs" is appended to the end.
word1:  a   b 
word2:    p   q   r   s
merged: a p b q   r   s
```

<strong>Example 3:</strong>

```
Input: word1 = "abcd", word2 = "pq"
Output: "apbqcd"
Explanation: Notice that as word1 is longer, "cd" is appended to the end.
word1:  a   b   c   d
word2:    p   q 
merged: a p b q c   d
```

<strong>Constraints:</strong>

- `1 <= word1.length, word2.length <= 100`
- `word1` and `word2` consist of lowercase English letters.

출처: LeetCode, https://leetcode.com/problems/merge-strings-alternately
