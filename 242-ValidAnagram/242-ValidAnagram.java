// Last updated: 12/26/2026, 12:27:32 AM
class Solution {
    public boolean isAnagram(String s, String t) {
      //  convert the strings into lowercase 
        s = s.toLowerCase();
        t = t.toLowerCase();

      //  remove the spaces
        s=s.replace(" ", "");
        t=t.replace(" ","");

        // creating integer array 
        int[] Counts = new int[26];

         //count characters in string and increase the count 
        for(int i=0; i <s.length();i++){
            Counts[s.charAt(i)-'a']++;
        }

           //decrease character count from the second string
        for(int i=0;i<t.length();i++){
            Counts[t.charAt(i)-'a']--;
        }

        //check the array container is empty or not 
        for(int i=0;i<Counts.length;i++){
            int count = Counts[i];
            if(count!=0)
            return false;
        }
        return true;
    }
}