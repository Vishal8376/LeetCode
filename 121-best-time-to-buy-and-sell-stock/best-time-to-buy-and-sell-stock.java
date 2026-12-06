class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        for(int i = 0; i < prices.length; i++){
            if (prices[i] < min) min = prices[i]            ;
            int p = prices[i] - min;
            if(p > max) max = p;
        }
       return max;
    }
}