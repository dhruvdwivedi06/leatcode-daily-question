class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                d[l]++;
                d[r + 1]--;
            }
        }

        boolean[] covered = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += d[i];
            covered[i] = cur > 0;
        }

        int ans = 0;
        int i = 0;
        while (i < n) {
            if (covered[i]) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }
        return ans;
    }
}