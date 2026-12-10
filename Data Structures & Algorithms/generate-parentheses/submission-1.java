class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        backtrack(0,0,n,list,new StringBuilder());
        return list;
    }
    public void backtrack(int open ,int close,int n, List<String> list ,StringBuilder temp ){
        if(n == open && close == n){
            list.add(temp.toString());
            return;
        }
        if( open < n){
            temp.append('(');
            backtrack(open+1,close,n,list,temp);
            temp.deleteCharAt(temp.length() - 1);
        }
        if( close < open){
            temp.append(')');
            backtrack(open,close+1,n,list,temp);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}
