class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        backtracking(nums,0,list,new ArrayList<>());
        return list;
    }
    public void backtracking(int[] nums,int start,List<List<Integer>> list,List<Integer> curr){
        list.add(new ArrayList<>(curr));

        for(int i=start;i<nums.length;i++){
            curr.add(nums[i]);
            backtracking(nums,i+1,list,curr);
            curr.remove(curr.size()-1);
        }
    }
}
