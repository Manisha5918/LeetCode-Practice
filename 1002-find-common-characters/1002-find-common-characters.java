class Solution {
    public List<String> commonChars(String[] words) {

    int[] arr=new int[26];

    for(char ch:words[0].toCharArray()){
        arr[ch-'a']++;
    }

    for(int i=1;i<words.length;i++){
        int[] arr1=new int[26];

        for(char c:words[i].toCharArray()){
            arr1[c-'a']++;
        }

        for(int j=0;j<26;j++){
            arr[j]=Math.min(arr[j],arr1[j]);
        }
    }

    List<String> result=new ArrayList<>();

    for(int i=0;i<26;i++){
        while(arr[i]>0){
            result.add(""+(char)(i+'a'));
            arr[i]--;
        }
    }


return result;
        
    }
}