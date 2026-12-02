class Solution {
    public int romanToInt(String s) {

       Map<Character, Integer> map = Map.ofEntries(
            Map.entry('I', 1), Map.entry('V', 5), Map.entry('X', 10),
            Map.entry('L', 50), Map.entry('C', 100), Map.entry('D', 500),
            Map.entry('M', 1000));

        int total=0;
        int prev=0;

        for(int i=s.length()-1;i>=0;i--){
            int curr=map.get(s.charAt(i));

            if(curr<prev)
                total-=curr;
            
            else
                total+=curr;
            
            prev=curr;
            
            
        }
        
        return total;
        
    }
}