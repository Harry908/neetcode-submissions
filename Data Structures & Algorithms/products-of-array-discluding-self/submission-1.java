class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int zeros = 0;
        for(int n : nums) {
            if (n != 0) {
                prod *= n;
            } 
            else {
                zeros++;
                if (zeros > 1) {
                    prod = 0;
                    break;
                }
            }
        }
        for (int i = 0; i < nums.length ; i++) {
            if (zeros > 0) {
                nums[i] = (nums[i] == 0) ? prod : 0;
            }
            else {
                nums[i] = prod / nums[i];
            }
        }

        return nums;
    }
}  
