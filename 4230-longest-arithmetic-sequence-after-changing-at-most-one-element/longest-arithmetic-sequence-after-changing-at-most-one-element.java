class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of arithmetic subarray ending at i with diff nums[i] - nums[i - 1]
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = Math.min(n, 3);

        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i] - nums[i - 1];
            long d0 = (long) nums[i - 1] - nums[i - 2];
            if (d1 == d0) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            // Extend an arithmetic run by modifying one neighboring element
            ans = Math.max(ans, Math.min(n, left[i] + 1));
        }

        // right[i]: length of arithmetic subarray starting at i with diff nums[i + 1] - nums[i]
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, Math.min(n, 3));

        for (int i = n - 3; i >= 0; i--) {
            long dNext = (long) nums[i + 1] - nums[i];
            long dAfter = (long) nums[i + 2] - nums[i + 1];
            if (dNext == dAfter) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }

        // Try replacing nums[i] to bridge left (ending at i - 1) and right (starting at i + 1)
        for (int i = 1; i <= n - 2; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;

                int lLen;
                if (i == 1) {
                    lLen = 1;
                } else if ((long) nums[i - 1] - nums[i - 2] == d) {
                    lLen = left[i - 1];
                } else {
                    lLen = 1;
                }

                int rLen;
                if (i == n - 2) {
                    rLen = 1;
                } else if ((long) nums[i + 2] - nums[i + 1] == d) {
                    rLen = right[i + 1];
                } else {
                    rLen = 1;
                }

                ans = Math.max(ans, lLen + 1 + rLen);
            }
        }

        return ans;
    }
}