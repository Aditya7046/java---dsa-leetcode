// Last updated: 12/28/2026, 8:04:02 PM
1class Solution {
2    public int hammingWeight(int n) {
3        int count = 0;
4        while(n>0){
5            int r = n%2;
6            count+=r;
7            n/=2;
8
9        }
10        return count;
11    }
12}