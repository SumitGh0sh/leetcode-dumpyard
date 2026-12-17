class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftLen = new int[n];
        long[] leftDiff = new long[n];
        leftLen[0] = 1;
        leftLen[1] = 2;
        leftDiff[1] = (long) nums[1] - nums[0];

        int ans = 2;
        for (int i = 2; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            leftDiff[i] = diff;
            if (diff == leftDiff[i - 1]) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            ans = Math.max(ans, leftLen[i]);
        }

        int[] rightLen = new int[n];
        long[] rightDiff = new long[n];
        rightLen[n - 1] = 1;
        rightLen[n - 2] = 2;
        rightDiff[n - 2] = (long) nums[n - 1] - nums[n - 2];

        ans = Math.max(ans, rightLen[n - 2]);
        for (int i = n - 3; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            rightDiff[i] = diff;
            if (diff == rightDiff[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            ans = Math.max(ans, rightLen[i]);
        }

        // Extend one side by changing a neighbor
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, leftLen[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, rightLen[i + 1] + 1);
            }
        }

        // Bridge across index i by replacing nums[i]
        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 != 0) {
                continue;
            }
            long d = span / 2;

            int leftCount = 1;
            if (i >= 2 && leftDiff[i - 1] == d) {
                leftCount = leftLen[i - 1];
            }

            int rightCount = 1;
            if (i + 2 < n && rightDiff[i + 1] == d) {
                rightCount = rightLen[i + 1];
            }

            ans = Math.max(ans, leftCount + 1 + rightCount);
        }

        return ans;
    }
}