class Solution {
    public String addBinary(String s1, String s2) {
        // code here
        
        int n = s1.length();
        int m = s2.length();
        StringBuilder ans = new StringBuilder();
        if(n<m){
            return addBinary(s2,s1);
            // genius move 
        }
        
        int carry, res;
        carry = 0;
        res = 0;
        
        int i = 0;
        
        
        while(i < n || i < m){
            if(i >= m)
                res = s1.charAt(n-i-1) - '0' + carry ;
            else
                res = s1.charAt(n-i-1) - '0' + s2.charAt(m-i-1) - '0' + carry;
            switch (res) {
                case 0 : 
                    ans.append('0');
                    carry = 0;
                    break;
                case 1 : 
                    ans.append('1');
                    carry = 0;
                    break;
                case 2 :
                    ans.append('0');
                    carry = 1;
                    break;
                case 3 : 
                    ans.append('1');
                    carry = 1;
                    break;
            }
            res = 0;
            i++;
        }
        
        if(carry == 1){
            ans.append('1');
        }
        // Collections.sort(ans);
        //now trimming the zeros
        ans.reverse();
        
        for(i = 0; i<ans.length(); i++ ){
            if(ans.charAt(i) == '1') break;
        }
        if(i == ans.length()) return "0";
        
        return ans.toString().substring(i);
    }
}
