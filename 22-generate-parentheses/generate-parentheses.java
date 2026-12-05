class Solution {
    public void genPar(StringBuilder par, List<String> res, int open, int close, int n) {
        if (par.length() == 2 * n) {
            res.add(par.toString());
            return;
        }

        if (open < n) {
            par.append('(');
            genPar(par, res, open + 1, close, n);
            par.deleteCharAt(par.length() - 1);
        }

        if (close < open) {
            par.append(')');
            genPar(par, res, open, close + 1, n);
            par.deleteCharAt(par.length() - 1);
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        genPar(new StringBuilder(), res, 0, 0, n);
        return res;
    }
}
