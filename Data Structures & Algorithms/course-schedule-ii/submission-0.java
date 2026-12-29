class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        int n = numCourses;
        int[] indegree = new int[n];
        int[] res = new int[n];

        // putting indegree
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int[] pre:prerequisites){
            list.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        int count = 0;
        for(int i=0;i<n;i++){
            if(indegree[i] == 0) q.offer(i);
        }
        while(!q.isEmpty()){
            int t = q.poll();
            res[count++] = t;

            for(int nu: list.get(t)){
                indegree[nu]--;

                if(indegree[nu] == 0) q.offer(nu);
            }
        }
        return count == n ? res : new int[0];
    }
}
