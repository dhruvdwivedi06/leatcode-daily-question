import java.util.*;

class Solution {
    private List<Integer> topo(int size, List<List<Integer>> adj, int[] indeg) {
        Deque<Integer> q = new ArrayDeque<Integer>();
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) q.add(i);
        }
        List<Integer> order = new ArrayList<Integer>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                indeg[v]--;
                if (indeg[v] == 0) q.add(v);
            }
        }
        if (order.size() != size) {
            return new ArrayList<Integer>();
        }
        return order;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCnt = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCnt;
                groupCnt++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<List<Integer>>();
        List<List<Integer>> groupAdj = new ArrayList<List<Integer>>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<Integer>());
        for (int i = 0; i < groupCnt; i++) groupAdj.add(new ArrayList<Integer>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[groupCnt];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemAdj.get(b).add(i);
                itemIndeg[i]++;
                if (group[b] != group[i]) {
                    groupAdj.get(group[b]).add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topo(n, itemAdj, itemIndeg);
        List<Integer> groupOrder = topo(groupCnt, groupAdj, groupIndeg);
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        List<List<Integer>> buckets = new ArrayList<List<Integer>>();
        for (int i = 0; i < groupCnt; i++) buckets.add(new ArrayList<Integer>());
        for (int item : itemOrder) buckets.get(group[item]).add(item);

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : buckets.get(g)) {
                res[idx++] = item;
            }
        }
        return res;
    }
}