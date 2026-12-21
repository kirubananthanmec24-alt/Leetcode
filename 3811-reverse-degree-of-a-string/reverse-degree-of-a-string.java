class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            int k='z'-s.charAt(i)+1;
            sum=sum+k*(i+1);
        }
        return sum;
        
    }
}