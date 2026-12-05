class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] arr=new int[nums.length];
        int x=0;
        int l=nums.length-1;

         for(int num:nums){
            if(num%2==0){
                arr[x]=num;
                x++;
            }
            else{
                arr[l]=num;
                l--;
            }
         }
        return arr;
    }
}