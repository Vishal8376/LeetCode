class Solution {
    public boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public String longestPalindrome(String s) {
        int length = s.length();
        int l = 0;
        int r = length - 1;
        String longest = "";

        while (l < length) {
            if ((r - l + 1) > longest.length() && isPalindrome(s, l, r)) {
                longest = s.substring(l, r + 1);
            }
            
            r--;
            
            if (r < l) {
                l++;
                r = length - 1;
            }
        }
        
        return longest;
    }
}
