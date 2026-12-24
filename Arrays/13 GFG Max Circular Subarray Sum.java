class Solution {
    public int maxCircularSum(int arr[]) {
        // code here
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int maxEnding = 0;
        int n = arr.length;
        if(n == 1){
            return arr[0];
        }
        //maximum subarray by kadane's algo expected approach
        for(int i = 0; i<n ; i++){
            maxEnding = Math.max(maxEnding+arr[i], arr[i]);
            max = Math.max(max, maxEnding);
        }
        int res = max ;
        
        int minEnding = 0;
        for(int i = 0; i<n ; i++){
            minEnding = Math.min(minEnding+arr[i], arr[i]);
            min = Math.min(min, minEnding);
        }
        
        int sum = 0;
        for(int i = 0 ; i<n ; i++){
            sum += arr[i];
        }
        if(sum != min)
        res = Math.max(max, sum-min);
        return res;
        
        
        //prefix and suffix sum better than brute force approach
        int n = arr.length;
        int suffixSum = arr[n - 1];

        // maxSuffix array to store the value of 
        // maximum suffix occurred so far.
        int[] maxSuffix = new int[n + 1];
        maxSuffix[n - 1] = arr[n - 1];

        for(int i = n - 2; i >= 0; i--) {
            suffixSum = suffixSum + arr[i];
            maxSuffix[i] = Math.max(maxSuffix[i + 1], suffixSum);
        }

        // circularSum is Maximum sum of circular subarray
        int circularSum = arr[0];

        // normalSum is Maximum sum subarray considering 
        // the array is non-circular
        int normalSum = arr[0];

        int currSum = 0;
        int prefix = 0;

        for(int i = 0; i < n; i++) {
            
            // Kadane's algorithm
            currSum = Math.max(currSum + arr[i], arr[i]);
            normalSum = Math.max(normalSum, currSum);
          
			// Calculating maximum Circular Sum
            prefix = prefix + arr[i];
            circularSum = Math.max(circularSum, prefix + maxSuffix[i + 1]);
        }

        return Math.max(circularSum, normalSum);
    }
}
