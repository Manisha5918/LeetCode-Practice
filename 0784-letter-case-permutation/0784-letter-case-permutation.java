class Solution {

    List<String> ans=new ArrayList<>();
    public List<String> letterCasePermutation(String s) {
        
        method(s.toCharArray(),0);

        return ans;
    }

    public void method(char[] arr, int index){
        if(index==arr.length){
            ans.add(new String(arr));
            return;
        }

        if(Character.isDigit(arr[index])){
            method(arr,index+1);
        }
        else{
            arr[index]=Character.toLowerCase(arr[index]);
            method(arr,index+1);


            arr[index]=Character.toUpperCase(arr[index]);
            method(arr,index+1);

        }
    }
}