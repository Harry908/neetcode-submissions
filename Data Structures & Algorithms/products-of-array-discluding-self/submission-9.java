class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        res[0] = 1;

        int runProd = 1;
        for (int i = 0; i < res.length; i++) {
            res[i] = runProd;
            runProd *= nums[i]; 
        }
        runProd = 1;
        for (int i = res.length -1; i >=0 ; i--) {
            res[i] *= runProd;
            runProd *= nums[i];
        }

        return res;

    }
}  
