class Solution {
    public boolean checkDistances(String s, int[] distance) {
         for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            int dist = distance[idx];
            
            if (dist == -1)
                continue;
            
            int next = i + dist + 1;
            if (next >= s.length() || s.charAt(next) != s.charAt(i))
                return false;
            
            distance[idx] = -1;
        }
        return true;
    }
}