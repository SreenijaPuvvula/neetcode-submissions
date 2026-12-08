class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int length = nums.length;
        int[] res = new int[length - k + 1];
        int count = 0, j=0;

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < length; i++) {
            if (queue.peek() != null) {
                if (nums[i] > queue.peek()) {
                    queue.clear();
                }
                else if(nums[i] > queue.peekLast()){
                    while(queue.peekLast()!=null && nums[i]>queue.peekLast()){
                        queue.pollLast();
                    }
                }
            }

            if(queue.size()<k){
                queue.offer(nums[i]);
            }
            count++;
            if(count==k){
              res[j] = queue.peek();
              j++;
              if(nums[i-(k-1)]==queue.peek()){
                queue.poll();
              }
              count--;
            }
        }
        return res;
    }
}
