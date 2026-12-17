import java.util.*;
class Solution {
    public void find(int[] arr, int target, int i,    
                      ArrayList<Integer> temp,
                     List<List<Integer>> ans) {
                        if (target == 0) {
                        ans.add(new ArrayList<>(temp));
            return;
        }
        if (i == arr.length || target < 0) {
            return;
        }
        temp.add(arr[i]);
        find(arr, target - arr[i], i, temp, ans);
        temp.remove(temp.size()-1);
        find(arr,target,i+1,temp,ans);}
          public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
         find(candidates, target, 0, temp, ans);
         return ans;}}

      