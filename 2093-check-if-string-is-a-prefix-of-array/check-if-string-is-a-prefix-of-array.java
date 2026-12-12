class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String p="";
        int k=s.length();
        for(int i=0;i<words.length;i++){
            p=p+words[i];
        
        if(p.equals(s)){
            return true;
        }}
        if(p.length()>k){
            return false;
        }
        return false;}}
      

       