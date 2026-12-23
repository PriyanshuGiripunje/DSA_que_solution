class Solution {
    public int missingNumber(int[] arr) {
        // code here
        //naive approach
        // Arrays.sort(arr);
        // int n = arr.length;
        // int idx = 1;
        // for(int i = 0; i<n ; i++ ){
        //     while(i<n && arr[i] <= 0){ i++ ;}
        //     // if(i>=n) break;
        //     if(i<n && arr[i] == idx ){idx++;}
        //     else if(i<n && arr[i] > idx ){ return idx;}
        // }
        // return idx;
        
        //below is the Visited array approach
        // int n = arr.length;
        // boolean [] vis = new boolean[n];
        
        // for(int i = 0; i<n ;i++){
        //     if(arr[i] > 0 && arr[i] <= n){
        //         vis[arr[i] - 1] = true;
        //     }
        // }
        // for(int i = 0; i<n ; i++){
        //     if(vis[i] == false){
        //         return i+1;
        //     }
        // }
        // return n+1;
        
        //below is the cycle sort approach (expected approach)
        
        int n = arr.length;
        int temp = 0;
        for(int i = 0; i<n ; i++){
            while(arr[i] > 0 && arr[i] <=n && arr[i] != arr[arr[i]-1] ){
                temp = arr[arr[i] - 1];
                arr[arr[i] - 1] = arr[i] ;
                arr[i] = temp;
            }
        }
        
        // check for anomally
        for(int i = 0; i<n ;i++){
            if(arr[i]-1 != i){
                return i+1;
            }
        }
        return n+1;
    }
}
