class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        solve(0, 0, "", n, result);

        return result;
    }

    private void solve(int open, int close, String temp,
                       int n, List<String> result) {

        if (open == n && close == n) {
            result.add(temp);
            return;
        }

        if (open < n) {
            solve(open + 1, close, temp + "(", n, result);
        }

        if (close < open) {
            solve(open, close + 1, temp + ")", n, result);
        }
    }
}