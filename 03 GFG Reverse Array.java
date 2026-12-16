class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int t = 0;
        for(int i =0,  j = arr.length-1; i< arr.length/2 ; i++,j--){
            t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
    }
}
