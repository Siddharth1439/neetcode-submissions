class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();

        if (digits.isEmpty())
            return res;

        String[] map = {"", "", "abc", "def", "ghi",
                        "jkl", "mno", "pqrs", "tuv", "wxyz"};

        dfs(digits, 0, map, new StringBuilder(), res);
        return res;
    }

    private void dfs(String digits, int i, String[] map,
                     StringBuilder sb, List<String> res) {

        if (i == digits.length()) {
            res.add(sb.toString());
            return;
        }

        String letters = map[digits.charAt(i) - '0'];

        for (char ch : letters.toCharArray()) {
            sb.append(ch);

            dfs(digits, i + 1, map, sb, res);

            sb.deleteCharAt(sb.length() - 1);
        }
    }
}