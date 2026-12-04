class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i=0;
        for( i=0; i<=n/2; i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                break;
                
            }
            if(s.charAt(i)!=s.charAt(n-i-1) && i==n/2){
                i=-1;
                break;
            }
            
        }
        return i;
        
        
        

        
    }
}