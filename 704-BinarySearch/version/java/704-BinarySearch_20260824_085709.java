// Last updated: 8/24/2026, 8:57:09 AM
1class Solution {
2    public int search(int[] nums, int target) {
3        int n = nums.length;
4        int l =0;
5        int r = n-1;
6        while(l<=r){
7        int mid = (l+r)/2;
8           if (nums[mid] == target){
9            return mid;
10           }
11           else if (nums[mid]<target){
12            l = mid+1;
13           }
14           else{
15            r = mid-1;
16           }
17        }
18          return -1;
19    }
20}