// Last updated: 12/26/2026, 12:27:34 AM
class Solution {
    public boolean containsDuplicate(int[] nums) {
        //this line creates hashset to store integer 
        Set<Integer> intSet = new HashSet<>();
       // iterate over all elements
        for(int i=0;i<nums.length;i++){
            int num = nums[i];

           // it check the element is present in the hashset or not 
            if(intSet.contains(num))
            return true;
           // add the element to the hashset 
             intSet.add(num);
             }
            return false;
        }
    }
