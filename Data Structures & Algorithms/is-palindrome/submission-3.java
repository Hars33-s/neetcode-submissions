class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
       int i=0;
       int n=s.length()-1;
       while( i<n ){
        
        while(i<n && !Character.isLetterOrDigit(s.charAt(i))) i++;
        
        while(n>i && !Character.isLetterOrDigit(s.charAt(n))) n--;
        
        if(s.charAt(i)!=s.charAt(n)) return false;
        
            i++;
            n--;
        
       } 
       return true;
    }
}
