class Solution {
    public String reversePrefix(String s, int k) {
        String r="";
        String p="";
        for(int i=k-1;i>=0;i--){
            r=r+s.charAt(i);}
            for(int i=k;i<s.length();i++){
                p=p+s.charAt(i);
            }
        return r+p;
        
    }
}