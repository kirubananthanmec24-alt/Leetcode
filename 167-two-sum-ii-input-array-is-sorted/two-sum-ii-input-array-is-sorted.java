class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n1=0;
        int n2=numbers.length-1;
        while(n1<n2){
       if(numbers[n1]+numbers[n2]==target){
        return new int [] {n1+1,n2+1};}
        else if(numbers[n1]+numbers[n2]>target){
            n2--;}
            else{
                n1++;}}return new int[]{0};}}