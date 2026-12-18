class Solution {
    public boolean isAnagram(String s, String c) {
       if(s.length()!=c.length()){return false;}
        int[] arr=new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        for(int i=0;i<c.length();i++){
            arr[c.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++){
            if(arr[i]!=0){return false;}
        }
        return true;  
    }
}
