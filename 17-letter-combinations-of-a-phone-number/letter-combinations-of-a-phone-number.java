class Solution {
    public void solve(String digits, String[] arr, int ind,
                      String res, List<String> ans) {

        if (ind == digits.length()) {
            ans.add(res);
            return;
        }

        String letters = arr[digits.charAt(ind) - '2'];

        for (char c : letters.toCharArray()) {
            solve(digits, arr, ind + 1, res + c, ans);
        }
    }

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0)
            return new ArrayList<>();

        String[] arr = {
            "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();
        solve(digits, arr, 0, "", ans);
        return ans;
    }
}