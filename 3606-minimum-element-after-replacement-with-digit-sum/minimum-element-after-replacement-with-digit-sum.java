class Solution {
    public int minElement(int[] nums) {
        int min=Integer.MAX_VALUE;
        int [] a=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int k=0;
            int j=nums[i];
            while(j!=0){
                int r=j%10;
                k+=r;
                j/=10;
            }
            min=Math.min(min,k);

        }
       
        return min;}}
