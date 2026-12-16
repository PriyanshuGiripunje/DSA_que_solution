class Solution {
    public static void reverse(int[] arr,int start, int end){
        int t=0;
        int s = arr.length;
        while (start < end){
            t = arr[start];
            arr[start] = arr[end];
            arr[end] = t;
            start ++;
            end --;
        }
    }
    
    void nextPermutation(int[] arr) {
        // code here
        int t=0;
        int pivot = -1;
        int s = arr.length;
        // first search for pivot
        for (int i = 0;i<s-1 ; i++){
            if(arr[i] < arr[i+1]){
                pivot = i;
            }
        }
        if(pivot == -1){
            //reverse the array
            reverse(arr, 0,s-1);
            return;
        }
        int next = Integer.MAX_VALUE;
        int index_next=0;
        for(int i = pivot+1;i<s  ; i++){
            if(arr[i] > arr[pivot] && arr[i] <= next){
                next = arr[i];
                index_next = i;
                continue;
            }//else if(i == s-1 && index_next == 0){
               // index_next = s-1;
            //}
        }
        t = arr[index_next];
        arr[index_next] = arr[pivot];
        arr[pivot] = t;
        reverse(arr, pivot+1, s-1);
        
    }
}
