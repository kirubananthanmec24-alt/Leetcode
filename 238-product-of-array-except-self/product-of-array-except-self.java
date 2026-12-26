class Solution {
    public int[] productExceptSelf(int[] nums){
        int n = nums.length;
        int[]a=new int[n];
        int b=1;
        for(int i = 0;i<n;i++) {
            a[i] = b;
            b*= nums[i];}
            b=1;
        for(int i = n-1;i>=0;i--) {
            a[i] *= b;
            b*= nums[i];
        }

        return a;
    }
}