class Solution {
    public void rotateArr(int arr[], int d) {
        // code here
        // if(d > arr.length){
            d = d % arr.length ;
        // } this can be applied to every cases 
        if (d == 0)
        return;
        int t = 0;
        //for the 1st reverse loop
        for(int i = 0, j=d-1; i<d/2;i++,j--){
            t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
        //for the 2nd part length - d
        for(int i = d, j=arr.length-1; i< (arr.length-d)/2 + d;i++,j-- ){
            t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
        //for the last and final reversal of the whole array
        for(int i = 0, j=arr.length-1; i<arr.length/2;i++,j-- ){
            t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
    }
}
