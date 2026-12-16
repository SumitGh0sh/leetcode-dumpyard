class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftRun = new int[n];
        leftRun[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                leftRun[i] = leftRun[i - 1] + 1;
            } else {
                leftRun[i] = 1;
            }
            ans = Math.max(ans, leftRun[i]);
        }

        int[] rightRun = new int[n];
        rightRun[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                rightRun[i] = rightRun[i + 1] + 1;
            } else {
                rightRun[i] = 1;
            }
            ans = Math.max(ans, rightRun[i]);
        }

        for (int i = 0; i < n; i++) {
            // Extend only the left run by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, leftRun[i - 1] + 1);
            }
            // Extend only the right run by replacing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, rightRun[i + 1] + 1);
            }
            // Bridge leftRun[i - 1] and rightRun[i + 1] across nums[i]
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, leftRun[i - 1] + 1 + rightRun[i + 1]);
            }
        }

        return ans;
    }
}