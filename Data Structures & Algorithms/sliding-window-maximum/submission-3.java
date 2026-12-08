class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int length = nums.length;
        int[] res = new int[length - k + 1];
        int count = 0, j = 0;

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < length; i++) {
            while (!queue.isEmpty() && nums[i] > queue.peekLast()) {
                queue.pollLast();
            }
            queue.offer(nums[i]);
            count++;
            if (count == k) {
                res[j] = queue.peekFirst();
                j++;
                if (nums[i - (k - 1)] == queue.peekFirst()) {
                    queue.pollFirst();
                }
                count--;
            }
        }
        return res;
    }
}
