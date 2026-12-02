class Solution {
    public int titleToNumber(String columnTitle) {
        int[] val = new int[26];

        for(int i = 0 ; i < val.length ; i++)
            val[i] = i + 1;
        
        int ind = columnTitle.length() - 1;
        int col = 0 , pow = 1;
        while(ind >= 0){
            col += pow * val[(columnTitle.charAt(ind) - 65)];
            pow *= 26;
            ind--;
        }

        return col;
    }
}