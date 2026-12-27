// Last updated: 12/27/2026, 11:31:52 AM
1class Solution {
2    public boolean isPowerOfTwo(int n) {
3        if(n ==0){
4            return false ;
5
6        }
7        while(n!=1){
8            if(n%2!=0){
9                return false;
10            }
11            else{
12                n=n/2;
13            }
14        }
15        return true;
16    }
17}