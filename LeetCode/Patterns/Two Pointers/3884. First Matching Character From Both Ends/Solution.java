class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            char first=s.charAt(i);
            char last=s.charAt(n-i-1);
            if(first == last){
                return i;
            }
        }
        return -1;
    }
}