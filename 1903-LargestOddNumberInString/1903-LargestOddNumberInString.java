// Last updated: 12/26/2026, 12:26:59 AM
class Solution {
    public String largestOddNumber(String num) {

        for(int i=num.length()-1; i>=0; i--){

            // if odd or even 
            if(num.charAt(i)%2==1){

                return num.substring(0,i+1);
            }
        }
        return "";
    } 
}