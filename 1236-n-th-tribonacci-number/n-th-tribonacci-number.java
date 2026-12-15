class Solution {
    public int tribonacci(int n) {
        if(n==0){
            return 0;
        }
        int k=0;
        int l=1;
        int c=1;
        int p=0;
        for(int i=3;i<=n;i++){
            int d= k+l+c;
            k=l;
            l=c;
            c=d;
        }
        return c;}}