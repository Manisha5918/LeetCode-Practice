class Solution {
    public boolean isAnagram(String s, String t) {

        // char[] arr1=s.toLowerCase().toCharArray();
        // char[] arr2=t.toLowerCase().toCharArray();

        // Arrays.sort(arr1);
        // Arrays.sort(arr2);

        // return Arrays.equals(arr1,arr2);

        if (s.length()!=t.length()) return false;

        int[] count=new int[26];

        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }

        for(int num:count){
             if (num !=0){
                return false;
             }
        }
        return true;
    }
}