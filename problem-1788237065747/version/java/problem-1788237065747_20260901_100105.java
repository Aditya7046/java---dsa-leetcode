// Last updated: 9/1/2026, 10:01:05 AM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> ans = new ArrayList<>();
4        Arrays.sort(nums);
5       int n = nums.length;
6     
7       
8        for(int i =0; i <= n-2;i++){
9             
10       if(i >0&& nums[i] == nums[i-1]){
11        continue;
12       }
13       int  l = i+1;
14       int r = n-1;
15            while(l < r){
16                int sum = nums[i]+nums[l]+nums[r];
17                if(sum == 0){
18                    ans.add(Arrays.asList(nums[i],nums[l],nums[r]));
19
20               while (l < r && nums[l] == nums[l + 1]) {
21                        l++;
22                    }
23                    while (l < r && nums[r] == nums[r - 1]) {
24                        r--;
25                    }
26
27                    l++;
28                    r--;
29                } else if (sum < 0) {
30                    l++;
31                } else {
32                    r--;
33                }
34            }
35        }
36        return ans;
37    }
38}