// Last updated: 8/31/2026, 10:04:29 AM
1class Solution {
2    public int peakIndexInMountainArray(int[] arr) {
3        int l = 0;
4        int r = arr.length-1;
5        while (l < r){
6            int mid = l + (r-l)/2;
7            if (arr[mid] < arr[mid+1]){
8                l = mid +1;
9            }
10            else {
11                r = mid; 
12            }
13        }
14        return r;
15    }
16}