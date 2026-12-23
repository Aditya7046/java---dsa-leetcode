// Last updated: 12/23/2026, 8:51:41 PM
1class Solution {
2    public boolean isPalindrome(int x) {
3        int original = x;
4        int reverse = 0;
5
6        while (x > 0) {
7
8            int digit = x % 10;
9
10            reverse = reverse * 10 + digit;
11
12            x = x / 10;
13        }
14
15        return original == reverse;
16    
17    }
18}