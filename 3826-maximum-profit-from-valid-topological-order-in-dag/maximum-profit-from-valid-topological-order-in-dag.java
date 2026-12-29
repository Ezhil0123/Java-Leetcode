class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }
        int size = 1 << n;
        int[] dp = new int[size];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) != 0) continue;

                if ((mask & pre[i]) == pre[i]) {
                    int next = mask | bit;
                    dp[next] = Math.max(
                        dp[next],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }
        return dp[size - 1];
    }
}
