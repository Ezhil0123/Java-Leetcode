class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long tot = 0;
        for (int x : nums) {
            tot += x;
        }
        long lSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            lSum += nums[i];
            long rSum = tot - lSum;
            long lAvg = lSum / (i + 1);
            long rAvg = (i == n - 1) ? 0 : rSum / (n - i - 1);
            long diff = Math.abs(lAvg - rAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}