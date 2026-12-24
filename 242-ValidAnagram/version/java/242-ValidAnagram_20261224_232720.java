// Last updated: 12/24/2026, 11:27:20 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3      //  convert the strings into lowercase 
4        s = s.toLowerCase();
5        t = t.toLowerCase();
6
7      //  remove the spaces
8        s=s.replace(" ", "");
9        t=t.replace(" ","");
10
11        // creating integer array 
12        int[] Counts = new int[26];
13
14         //count characters in string and increase the count 
15        for(int i=0; i <s.length();i++){
16            Counts[s.charAt(i)-'a']++;
17        }
18
19           //decrease character count from the second string
20        for(int i=0;i<t.length();i++){
21            Counts[t.charAt(i)-'a']--;
22        }
23
24        //check the array container is empty or not 
25        for(int i=0;i<Counts.length;i++){
26            int count = Counts[i];
27            if(count!=0)
28            return false;
29        }
30        return true;
31    }
32}