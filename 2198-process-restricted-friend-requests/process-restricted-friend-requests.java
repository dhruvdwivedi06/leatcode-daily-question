class Solution {
    int[] parent;

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;


        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int ru = find(requests[i][0]);
            int rv = find(requests[i][1]);

            if (ru == rv) {
                res[i] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int rx = find(r[0]);
                int ry = find(r[1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                parent[ru] = rv;
                res[i] = true;
            }
        }
        return res;
    }
}