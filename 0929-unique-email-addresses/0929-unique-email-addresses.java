class Solution {
    public int numUniqueEmails(String[] emails) {

        Set<String> set=new HashSet<>();

        for(String s:emails){
            int at=s.indexOf("@");

            String name=s.substring(0,at);
            String domain=s.substring(at);

            int plus=s.indexOf("+");

            if(plus!=-1){
                name=s.substring(0,plus);
            }
            name=name.replace(".","");
            set.add(name + domain);
        }

        

        

        return set.size();
        
    }
}