import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((pre[v] & mask) != pre[v]) continue;
                int next = mask | (1 << v);
                int val = dp[mask] + score[v] * pos;
                if (val > dp[next]) dp[next] = val;
            }
        }
        return dp[full - 1];
    }
}