class Solution {
    public int reverseBits(int n) {
        StringBuilder sb = new StringBuilder(32);

        for (int i = 31; i >= 0; i--) {
            sb.append((n >>> i) & 1);
        }
        
        int num = 0;
        int ind = 0;
        int pow = 1;
        while(ind < sb.length()){
            num += pow * Character.getNumericValue(sb.charAt(ind));
            pow *= 2;
            ind++;
        }
        System.out.println(sb.toString());
        return num;
    }
}