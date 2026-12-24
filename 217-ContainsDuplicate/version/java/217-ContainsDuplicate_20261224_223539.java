// Last updated: 12/24/2026, 10:35:39 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        //this line creates hashset to store integer 
4        Set<Integer> intSet = new HashSet<>();
5       // iterate over all elements
6        for(int i=0;i<nums.length;i++){
7            int num = nums[i];
8
9           // it check the element is present in the hashset or not 
10            if(intSet.contains(num))
11            return true;
12           // add the element to the hashset 
13             intSet.add(num);
14             }
15            return false;
16        }
17    }
18