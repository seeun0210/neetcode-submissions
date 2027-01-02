# 334. Increasing Triplet Subsequence

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/increasing-triplet-subsequence

## 문제 설명

You are given an integer array `nums`.

Return `true` <em>if there exists a triple of indices</em> `(i, j, k)` <em>such that</em> `i < j < k` <em>and</em> `nums[i] < nums[j] < nums[k]`. If no such indices exists, return `false`.

<strong>Example 1:</strong>

```
Input: nums = [1,2,3,4,5]
Output: true
Explanation: Any triplet where i < j < k is valid.
```

<strong>Example 2:</strong>

```
Input: nums = [5,4,3,2,1]
Output: false
Explanation: No triplet exists.
```

<strong>Example 3:</strong>

```
Input: nums = [2,1,5,0,4,6]
Output: true
Explanation: One of the valid triplet is (1, 4, 5), because nums[1] == 1 < nums[4] == 4 < nums[5] == 6.
```

<strong>Constraints:</strong>

- `1 <= nums.length <= 5 * 105`
- `-231 <= nums[i] <= 231 - 1`

<strong>Follow up:</strong> Could you implement a solution that runs in `O(n)` time complexity and `O(1)` space complexity?

출처: LeetCode, https://leetcode.com/problems/increasing-triplet-subsequence
