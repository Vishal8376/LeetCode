class Solution {
    public String reverseVowels(String s) {
        int l = 0, r = s.length() - 1;
        String vowels = "aeiouAEIOU";
        StringBuilder sb = new StringBuilder(s);

        while (l < r) {
            while (l < r && vowels.indexOf(sb.charAt(l)) == -1)
                l++;

            while (l < r && vowels.indexOf(sb.charAt(r)) == -1)
                r--;

            char temp = sb.charAt(l);
            sb.setCharAt(l, sb.charAt(r));
            sb.setCharAt(r, temp);

            l++;
            r--;
        }
        return sb.toString();
    }
}