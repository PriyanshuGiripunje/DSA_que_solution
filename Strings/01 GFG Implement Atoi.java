//link to question : https://www.geeksforgeeks.org/batch/gfg-160-problems/track/string-gfg-160/problem/implement-atoi
class Solution {
    public int myAtoi(String s) {
        // code here
        int n = s.length();
        //checking for non number string
        boolean isNumber = false;
        for(int i = 0; i<n;i++){
            //if (Character.isDigit(s.charAt(i)))
            if(s.charAt(i) <= '9' && s.charAt(i) >= '0'){
                isNumber = true;
                break;
            }
        }
        if(!isNumber){
            return 0;
        }
        
        isNumber = false; //f means pos
        // int i = 0;
        
        long num = 0;
        // today's try
        boolean start = false;
        for(int i = 0 ; i<n ; i++){
            if(s.charAt(i) == ' ' && start == false) continue;
            if(s.charAt(i) == '+' && start == false) continue;
            if(s.charAt(i) == '-' && start == false) {
                isNumber = true;
                continue;
            }
            if(s.charAt(i) <= '9' && s.charAt(i) >= '0' ){
                start = true;
                num = num*10 + s.charAt(i) - '0';
                continue;
            }
            if(start == true) break;
            
        }
        
        if(isNumber){
            num *= -1;
        }
        if(num > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if(num < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        
        return (int)num;
        
        
    }
}
