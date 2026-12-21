class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        int size = prices.length;

        
        //lets try the brute force 
        // int prev = 0;
        // int res = 0;
        // for(int i = 0; i<size-1 ; i++){
        //     for(int j = i+1; j<size ; j++){
        //         if(prices[i] >= prices[j]) continue;
        //         if((prices[j] - prices[i]) > res){
        //             // prev = res;
        //             res = prices[j] -prices[i];
        //         }
        //     }
        // }
        
        //optimised approach would be to track min ele and reduce it as the loop progresses
        
        int min = prices[0];
        int res = 0;
        for(int i = 0; i<size; i++){
            if(prices[i] - min > res) res = prices[i] - min;
            if(prices[i] < min) min = prices[i];
        }
        
        return res;
    }
}
