class Solution {
    public int subtractProductAndSum(int n) {
        int p=1;
        int sum=0;

        int a=n;
      

        while(n>0){
            int num=n%10;
            sum+=num;
            p*=num;
            n/=10;

            
        }

        int ans = p-sum;

        return ans;
        
    }
}