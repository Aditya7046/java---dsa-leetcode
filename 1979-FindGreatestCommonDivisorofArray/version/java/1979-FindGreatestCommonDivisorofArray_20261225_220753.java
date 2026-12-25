// Last updated: 12/25/2026, 10:07:53 PM
1class Solution {
2    public int findGCD(int[] nums) {
3
4        int min = nums[0];
5        int max = nums[0];
6//finding min and max 
7        for (int i =0;i<nums.length;i++){
8            if(nums[i]<min){
9                min = nums[i];
10            }
11            if(nums[i]>max){
12                max = nums[i];
13            }
14        }
15
16        for(int i =min; i>=1;i--){
17            if(min%i==0 && max%i==0 ){
18                return i;
19            }
20        }
21        return 1;
22
23    }
24}