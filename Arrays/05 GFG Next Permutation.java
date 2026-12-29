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
        int n = arr.length;

        // Find the pivot index
        int pivot = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                pivot = i;
                break;
            }
        }

        // If pivot point does not exist, 
        // reverse the whole array
        if (pivot == -1) {
            reverse(arr, 0, n - 1);
            return ;
        }

        // Find the element from the right 
        // that is greater than pivot
        for (int i = n - 1; i > pivot; i--) {
            if (arr[i] > arr[pivot]) {
                swap(arr, i, pivot);
                break;
            }
        }

        // Reverse the elements from pivot + 1 to the end
        reverse(arr, pivot + 1, n - 1);
    
    }
}
