class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        int count = 0;
        int size = arr.length;
        int req = size/3;
        ArrayList<Integer> res  = new ArrayList<Integer>();
        
        //brute force approach
        // for (int i = 0;i<size ; i++){
        //     count = 1;
        //     if(res.contains(arr[i])){
        //         continue;
        //     }
        //     for(int j = i+1;j<size ; j++){
        //         if(arr[i] == arr[j]){
        //             count++;
        //             if(count > req){
        //                 if(! res.contains(arr[i]))
        //                 res.add(arr[i]);
        //                 break;
        //             }
        //         }
        //     }
        // }
        
        
        
        //Now the hashmap approach
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int ele : arr){
        //     map.put(ele, 1);
        // }
        // for(int i = 0; ;i++){
        //     map.get(arr[i], )
        // }
        
        
        
        
        //Now for the Moore's algorithm
        int ele1 = -1;
        int ele2 = -1;
        int count1 = 0;
        int count2 = 0;
        
        for(int i = 0; i<size; i++){
            if(arr[i] == ele1){ count1 ++;}
            else if(arr[i] == ele2){ count2 ++; }
            else if(count1 == 0){ ele1 = arr[i]; count1 += 1;}
            else if(count2 == 0){ ele2 = arr[i]; count2 += 1;}
            else{ count1--; count2--; }
        }
        //reseting the individual count to check freq of likely eles
        count1 = 0;
        count2 = 0;
        
        //counting their freq
        for(int ele : arr){
            if(ele == ele1){count1++;}
            else if(ele == ele2){count2++;}
        }
        
        if(count1 > req){
            res.add(ele1);
        }
        if(count2 > req){
            res.add(ele2);
        }
        
        Collections.sort(res);
        return res;
    }
}
