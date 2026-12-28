class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            freq.merge(nums[i], 1, Integer::sum);
        }

        PriorityQueue<Integer> heap = 
                                new PriorityQueue<>((a,b) -> freq.get(a) - freq.get(b));

        for (int key: freq.keySet()) {
            heap.add(key);
            if (heap.size()>k) {
                heap.poll();
            }
        }

        int[] res = new int[k];
        for(int i = 0; i < k; i++) {
            res[i]= heap.poll();
        }

        return res;     
    }
}
