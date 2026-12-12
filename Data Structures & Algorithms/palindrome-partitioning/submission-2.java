class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        dfs(s,res, new ArrayList<>(),0);
        return res;
    }
    private boolean isPali(String s, int left,int right){
        while(left < right){
            if(s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
    private void dfs(String s , List<List<String>> res , List<String> list,int i){
        if(s.length() == i){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int j = i; j < s.length() ;j++){
            if(isPali(s,i,j)){
                list.add(s.substring(i,j+1));
                dfs(s,res,list,j+1);
                list.remove(list.size()-1);
            }
        }

    }
}
