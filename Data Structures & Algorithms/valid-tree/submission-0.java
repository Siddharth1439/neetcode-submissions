class Solution {
    public boolean validTree(int n, int[][] edges) {

        if (edges.length != n - 1) return false;
        if (n == 1) return true;

        List<List<Integer>> list = new ArrayList<>();
        int[] degree = new int[n];

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] pre : edges) {
            list.get(pre[0]).add(pre[1]);
            list.get(pre[1]).add(pre[0]);

            degree[pre[0]]++;
            degree[pre[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int count = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            count++;
            degree[node] = 0;

            for (int nu : list.get(node)) {
                if (degree[nu] > 0) {
                    degree[nu]--;

                    if (degree[nu] == 1) {
                        q.offer(nu);
                    }
                }
            }
        }

        return count == n;
    }
}