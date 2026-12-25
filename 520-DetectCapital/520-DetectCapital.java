// Last updated: 12/26/2026, 12:27:24 AM
class Solution {
    public boolean detectCapitalUse(String word) {
       

 
    return word.equals(word.toUpperCase()) || 
           word.equals(word.toLowerCase()) || 
           (Character.isUpperCase(word.charAt(0)) && 
            word.substring(1).equals(word.substring(1).toLowerCase()));
}
}