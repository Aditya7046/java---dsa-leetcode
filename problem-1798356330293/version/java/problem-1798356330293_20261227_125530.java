// Last updated: 12/27/2026, 12:55:30 PM
1class Solution {
2    public int[] countBits(int n) {
3     
4       int [] ans = new int [n+1];
5       for(int i =1;i<=n;i++){
6        ans[i]= ans[i/2]+(i%2);
7       }
8       return ans;
9    }
10}