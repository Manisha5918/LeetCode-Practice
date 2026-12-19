class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> ans=new ArrayList<>();
        StringBuilder current=new StringBuilder();

        generate(current,0,0,n,ans);

        return ans;
    }
       public void generate (StringBuilder current,int open, int close,int n, List<String> ans){
        if(current.length()==n*2){
            ans.add(current.toString());
            return ;
        }

        if(open<n){
            current.append("(");

            generate(current,open+1,close,n,ans);

            current.deleteCharAt(current.length()-1);

            
        }

        if(open>close){

            current.append(")");

            generate(current,open,close+1,n,ans);

            current.deleteCharAt(current.length()-1);


        }
       
    }
}