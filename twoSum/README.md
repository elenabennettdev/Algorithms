# Two Sum

## My Summary
Given an array and a target, return indices of two numbers that add up to the target.

## Examples
Example 1:
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

Example 2:
Input: nums = [3,2,4], target = 6
Output: [1,2]

Example 3:
Input: nums = [3,3], target = 6
Output: [0,1]

## Approach (O(n))
Use a hash map to store value→index. For each x at i, check if target-x is in the map; if yes return [j,i]; else put x→i.

## Complexity
Time O(n), Space O(n)