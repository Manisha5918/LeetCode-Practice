class Solution {
    public int singleNumber(int[] nums) {
        Set<Integer> seen=new HashSet<>();

        for(int num:nums){
            if(seen.contains(num)){
                seen.remove(num);
            }
            else{
                seen.add(num);
            }
        }
        for(int x:seen){
            return x;
        }
return 0;
    }
}