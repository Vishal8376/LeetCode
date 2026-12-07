class Solution {
    public int maxVowels(String s, int k) {
        Set<Character> set = new HashSet<>();
        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');

        int[] count = new int[s.length()];
        count[0] = set.contains(s.charAt(0)) ? 1 : 0;
        int max  = count[0];

        for(int i = 1; i < s.length(); i++){
            count[i] = (set.contains(s.charAt(i))) ? count[i - 1] + 1 : count[i - 1];
            
            if(i >= k)
                max = max > (count[i] - count[i - k]) ? max : count[i] - count[i - k];
            else
                max = count[i];
        }

        return max;
    }
}