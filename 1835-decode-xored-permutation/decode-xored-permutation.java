class Solution {
    public int[] decode(int[] encoded) {
        int n = encoded.length + 1;
        int totalXor = 0;
        
        // 1. XOR all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            totalXor ^= i;
        }
        
        // 2. XOR all elements at odd indices in encoded
        int oddXor = 0;
        for (int i = 1; i < encoded.length; i += 2) {
            oddXor ^= encoded[i];
        }
        
        // 3. Deduce perm[0] and reconstruct the rest
        int[] perm = new int[n];
        perm[0] = totalXor ^ oddXor;
        
        for (int i = 0; i < encoded.length; i++) {
            perm[i + 1] = perm[i] ^ encoded[i];
        }
        
        return perm;
    }
}
