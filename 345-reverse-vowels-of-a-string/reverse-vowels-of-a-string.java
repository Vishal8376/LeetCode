class Solution {
    public String reverseVowels(String s) {
        int l = 0;
        int r = s.length() - 1;
        String vowels = "aeiouAEIOU";

        StringBuilder sb = new StringBuilder(s);
        while(l < r){
            if(vowels.indexOf(s.charAt(l)) != -1 && vowels.indexOf(s.charAt(r)) != -1){
                char temp = s.charAt(l);
                sb.setCharAt(l , s.charAt(r));
                sb.setCharAt(r , temp);
                l++;
                r--;
            }
            else if(vowels.indexOf(s.charAt(l)) != -1)
                r--;
            
            else if(vowels.indexOf(s.charAt(r)) != -1)
                l++;

            else{
                l++;
                r--;
            }
        }

        return sb.toString();
    }
}