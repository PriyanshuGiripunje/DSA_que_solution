class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        // Brute force approach
        // int res,sum ;
        // sum = 0;
        // int n = arr.length;
        // res = Integer.MIN_VALUE;
        // for(int i = 0 ;i<n ; i++,sum = 0){
        //     res = Math.max(res, arr[i]);
        //     sum += arr[i];
        //     for(int j = i+1; j<n ; j++){
        //         sum += arr[j];
        //         res = Math.max(res, sum);
        //     }
        // }
        // return res;
        
        
        //now the Kadane's algorithm
        int maxEnding = 0;
        int res = Integer.MIN_VALUE;
        
        int n = arr.length;
        
        for(int i = 0; i<n; i++){
            maxEnding = Math.max(maxEnding + arr[i], arr[i]);
            res = Math.max(maxEnding, res);
        }
        return res;
    }
}
