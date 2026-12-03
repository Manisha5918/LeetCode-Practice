class Solution {
    public int lengthOfLastWord(String s) {

        String word=s.trim();

        int l=0;

        for(int i=word.length()-1;i>=0;i--){
            if(word.charAt(i)==' '){
                break;
            }
            l++;
        }
return l;
        
    }
}