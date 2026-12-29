// Last updated: 12/29/2026, 3:08:16 PM
1class Solution {
2    public int countDigits(int num) {
3        int count = 0;
4        int temp = num;
5        while(temp >0){
6            int digit = temp%10;
7            if(num%digit == 0){
8                count++;
9            }
10            temp/=10;
11        }
12        return count;
13        
14    }
15}