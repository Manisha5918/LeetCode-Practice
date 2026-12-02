class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> list=new ArrayList<>();
        String prev="";

        for(String i : words){
            char[] arr=i.toCharArray();
            Arrays.sort(arr);

            String currword=new String(arr);

            if(!currword.equals(prev))
                list.add(i);
            
            prev=currword;
        }
return list;

        
    }
}