class Solution {
    public int maxProfit(int[] prices) {
        // code here
        int size = prices.length;
        int res = 0;
        
        for(int i=1; i<size ; i++){
            if(prices[i] > prices[i-1]  ){
                res = res +  prices[i] - prices[i-1];
            }
        }

        return res;
    }
}
