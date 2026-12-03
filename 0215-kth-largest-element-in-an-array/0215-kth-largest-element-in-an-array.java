class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // min heap of k elements

        for (int i = 0; i < k; i++) {
            pq.offer(nums[i]);
        }

        // if ele > largest do this

        for (int i = k; i < n; i++) {

            if (nums[i] > pq.peek()) {

                pq.poll();

                pq.offer(nums[i]);
            }
        }

        int ans = pq.poll();

        return ans;
    }
}