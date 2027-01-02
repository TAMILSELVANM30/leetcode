class Solution {
    public int secondHighest(String s) {
        boolean[] integer=new boolean[10];
        int n=s.length();
        int ans=0;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                integer[c-'0']=true;
            }
        }
        int count=0;
        for(int i=9;i>0;i--){
            if(integer[i]) count++;
            if(count==2) return i;
        }
        return -1;
    }
}