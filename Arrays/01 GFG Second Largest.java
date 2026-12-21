// link to question : https://www.geeksforgeeks.org/batch/gfg-160-problems/track/arrays-gfg-160/problem/second-largest3735
class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int b, s, e;
        b=-1;
        s=-1;
        // 1st max then will do the increment wala logic
        for (int i = 0;i<arr.length  ; i++ ){
            e = arr[i];
            if(e > b){
                s = b;
                b = e;
            }else{
                if(e>s && e!=b){
                    s = e;
                }
            }
        }
     
        return s;
        
