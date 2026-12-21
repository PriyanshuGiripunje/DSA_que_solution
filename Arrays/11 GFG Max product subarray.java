class Solution {
    
    int maxProduct(int[] arr) {
        // code here
        //Brute Force
        // int res = Integer.MIN_VALUE;
        // int n = arr.length;
        // int prd = 0;
        // for(int i = 0; i<n;i++){
        //     prd = arr[i];
        //     res = Math.max(arr[i], res);
        //     if(arr[i] == 0) continue;
        //     for(int j = i+1;j<n;j++){
        //         if(arr[j] == 0) {
        //             break;
        //         }
        //         prd *= arr[j];
        //         res = Math.max(res, prd);
        //     }
        // }
        // return res;
        
        //now optimum approach 1 
        // int maxEnding = arr[0];
        // int n = arr.length;
        // int res = arr[0];
        // int minEnding = arr[0];
        // int temp = 0;
        
        // for(int i = 1; i<n;i++){
            
        //     temp = Math.max(maxEnding*arr[i], Math.max( arr[i], minEnding*arr[i]));
        //     minEnding = Math.min(maxEnding*arr[i],Math.min(minEnding*arr[i],arr[i]));
        //     maxEnding = temp;
        //     res = Math.max(maxEnding, res);
        // }
        // return res;
        
        //now optimum approach 2 2 pointer approach
        int n = arr.length;
        int left2right = 1;
        int right2left = 1;
        int res = Integer.MIN_VALUE;
        
        for(int i = 0, j = n-1; i<n; i++,j-- ){
            if(left2right == 0) left2right = 1;
            if(right2left == 0) right2left = 1;
            
            left2right *= arr[i];
            right2left *= arr[j];
            res = Math.max(res,Math.max(left2right, right2left));
        }
        return res;
        
    }
}
