// VARUN NAEHA
       
class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int sum = 0;
        int[] a = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j] && i != j) {
                    count++;
                }
            }

            if (count != 0) {
                boolean found = false;

                for (int k = 0; k < sum; k++) {
                    if (a[k] == nums[i]) {
                        found = true;
                    }
                }

                if (!found) {
                    a[sum] = nums[i];
                    sum++;

                    if (sum == 2) {
                        return a;
                    }
                }
            }
        }

        return a;
    }
}
