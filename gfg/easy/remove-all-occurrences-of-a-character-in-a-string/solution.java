class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        // code here
        recursion(s, c, 0);
    }
    
    public void recursion(StringBuilder s, char c, int idx) {
        if(s.length() == idx) return;
        
        if(s.charAt(idx) == c) {
            
            s.deleteCharAt(idx);
            recursion(s, c, idx);
            
        } else {
            
            recursion(s, c, idx + 1);
            
        }    
    }
}