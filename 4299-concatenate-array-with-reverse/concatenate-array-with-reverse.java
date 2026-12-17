class Solution {
    public int[] concatWithReverse(int[] nums) {
        int [] k=new int[nums.length*2];
        for(int i=0;i<nums.length;i++){
            k[i]=nums[i];
            }
        for(int i=nums.length-1;i>=0;i--){
            k[nums.length+nums.length-1-i]=nums[i];
            
        }
        return k;
        
        
    }
}