class Solution {
    public String reorganizeString(String s) {

        int[] freq=new int[26];

        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }

        int max=0;
        for(int i=0;i<26;i++){
            max=Math.max(max,freq[i]);
        }

        if(max>(s.length()+1)/2){
            return "";
        }

        char[] ans=new char[s.length()];
        int index=0;
        for(int i=0;i<26;i++){
            if(freq[i]==max){
                while(freq[i]>0){

                    if(index>=s.length()){
                        index=1;
                    }
                    ans[index]=(char)(i+'a');
                    index+=2;
                    freq[i]--;
                }
            }

        }

        for(int i=0;i<26;i++){
            while(freq[i]>0){
                if(index>=s.length()){
                    
                    index=1;
 }
                    ans[index]=(char)(i+'a');

                    index+=2;
                    freq[i]--;
               
            }
        }
        return new String (ans);
    }
}