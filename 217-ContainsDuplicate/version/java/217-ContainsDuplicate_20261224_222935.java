// Last updated: 12/24/2026, 10:29:35 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        //this line creates hashset to store integer 
4        Set<Integer> intSet = new HashSet<>();
5       // iterate over all elements
6        for(int num:nums){
7
8           // it check the element is present in the hashset or not 
9            if(intSet.contains(num))
10            return true;
11           // add the element to the hashset 
12             intSet.add(num);
13             }
14            return false;
15        }
16    }
17