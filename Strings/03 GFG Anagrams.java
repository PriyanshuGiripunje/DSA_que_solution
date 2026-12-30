class Solution {
    public static boolean areAnagrams(String s1, String s2) {
        // code here
        //Brute force method
        // if(s1.length() != s2.length()) return false;
        // char[] S1 = s1.toCharArray();
        // char[] S2 = s2.toCharArray();
        // Arrays.sort(S1);
        // Arrays.sort(S2);
        // for(int i = 0; i<s1.length(); i++){
        //     if(S1[i] != S2[i]) return false;
        // }
        // return true;
        
        //now expected approach, 'HashMap'
        HashMap <Character, Integer> map1 = new HashMap<>();
        if(s1.length() != s2.length()) return false;
        
        for(int i = 0; i<s1.length();i++){
            if(!map1.containsKey(s1.charAt(i)) )
                map1.put(s1.charAt(i), 0);   //putting new values 
            else map1.replace(s1.charAt(i), map1.get(s1.charAt(i))+1);
            
        }
        
        //for the s2
        HashMap <Character, Integer> map2 = new HashMap<>();
        for(int i = 0; i<s1.length();i++){
            if(!map2.containsKey(s2.charAt(i)) )
                map2.put(s2.charAt(i), 0);   //putting new values 
            else map2.replace(s2.charAt(i), map2.get(s2.charAt(i))+1);
        }
        return map1.equals(map2);
        
    }
}
