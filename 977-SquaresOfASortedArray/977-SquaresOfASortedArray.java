// Last updated: 12/26/2026, 12:27:16 AM
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = n-1;
        int [] ans = new int[n];
        int update = n-1;
        for(int i =n-1; i >=0;i--){
            if(Math.abs(nums[l]) > Math.abs(nums[r])){
                ans[i] = nums[l]*nums[l];
                l++;
            }
            else{
                ans[i] = nums[r]*nums[r];
                r--;
            }
            // i--;
        }
        return ans;
    }
}