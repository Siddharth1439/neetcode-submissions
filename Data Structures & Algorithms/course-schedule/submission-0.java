class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        int[] indegree = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }

        for(int[] pre:prerequisites){
            list.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }
        int count = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i=0 ; i < numCourses ;i++){
            if(indegree[i] == 0) q.offer(i);
        }
        while(!q.isEmpty()){
            int node = q.poll();
            count++;
            for(int n: list.get(node)){
                indegree[n]--;

                if(indegree[n] == 0) q.offer(n);
            }

        }
        return count == numCourses;
        
    }
}
