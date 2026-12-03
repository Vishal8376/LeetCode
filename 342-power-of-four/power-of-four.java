class Solution {
    public boolean isPowerOfFour(int n) {
        int s = Integer.bitCount(n);
        if (s == 1 && Integer.toBinaryString(n).length() % 2 == 1)
            return true;
        return false;
    }
}