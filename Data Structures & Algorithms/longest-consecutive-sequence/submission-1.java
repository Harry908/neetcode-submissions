class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }
        int len = 0;
        for (int n : set) {
            if (set.contains(n-1)) {
                continue;
            }
            int count = 1;
            int num = n + 1;
            while (set.contains(num++)){
                count++;
            }
            len = Math.max(len,count);
        }
        return len;
    }
}
