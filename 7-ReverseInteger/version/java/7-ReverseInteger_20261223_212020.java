// Last updated: 12/23/2026, 9:20:20 PM
1class Solution {
2    public int reverse(int x) {
3        
4        int reverse = 0;
5        while(x!=0){
6            
7            int digit = x % 10;
8            
9            if (reverse > Integer.MAX_VALUE / 10 ||
10                reverse < Integer.MIN_VALUE / 10) {
11                return 0;
12            }
13             reverse = reverse * 10 + digit ;
14            x = x/10;
15        }
16        return reverse;
17    }
18}