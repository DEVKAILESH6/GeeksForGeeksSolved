# [Check Status](https://www.geeksforgeeks.org/problems/check-the-status/1?selectedLang=java&source=java-programming)
## Easy
Given two integers a and b, and an integer flag which is either 0 or 1, return true if either of the following conditions is satisfied:Exactly one of a or b is non-negative and flag is 0. Both a and b are negative and flag is 1.Otherwise, return false.Examples: Input: a = 1, b = -1, flag = 0
Output: true
Explanation: Since a is non-negative, b is negative, and flag is 0, the first condition holds true.Input: a = -182, b = -9121, flag = 1
Output: true
Explanation: Since both a and b are negative and flag is 1, the second condition holds true.Input: a = 5, b = 3, flag = 1
Output: false
Explanation: Neither condition 1 nor condition 2 holds, so the function returns false.

Constraints:-10^4 ≤ a, b ≤ 10^4
flag ∈ {0, 1}