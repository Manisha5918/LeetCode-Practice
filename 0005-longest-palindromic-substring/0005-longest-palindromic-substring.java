class Solution {

    public static String longestPalindrome(String s){

    int max=0;
    String ans="";

    for(int i=0;i<s.length();i++){
        for(int j=i;j<s.length();j++){
            if(palindrome(s,i,j) && j-i+1 > max){
                max=j-i+1;

                ans=s.substring(i,j+1);
            }
        }
         
    }
    return ans;
    }

    public static boolean palindrome(String s, int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        
    
   return true;  
    }
   
}