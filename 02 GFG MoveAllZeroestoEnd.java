class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int l=arr.length-1;
        // int a[] = new int[arr.length];
        int count = 0;
        // int t = 0;
        for (int i = 0 ; i<=l ; i++){
            if(arr[i] != 0){
                arr[count] = arr[i];
                count++;
            }else{
                continue;
            }
        }
        while(count<=l){
            arr[count] = 0;
            count++;
        }
        
    }
}
