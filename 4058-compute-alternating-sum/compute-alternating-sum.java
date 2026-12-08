class Solution {
    public int alternatingSum(int[] nums) {
        int sum=0,rum=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                sum+=nums[i];
            }
            else{
                rum+=nums[i];
            }
        }
        return sum-rum;
        
    }
}