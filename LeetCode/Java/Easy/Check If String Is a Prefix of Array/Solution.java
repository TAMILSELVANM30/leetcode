class Solution {
    public boolean isPrefixString(String s, String[] words) {
      int n=words.length;
      StringBuilder sb=new StringBuilder();
      boolean ans=false;
      for(String i:words){
        sb.append(i);
        for(char j=0;j<n;j++){
            if(sb.length()<n) continue;
            char c1=s.charAt(j);
            char c2=sb.charAt(j);
            if (c1==c2) ans=true;
            else ans=false;
        }
      }
      return ans;
    }
}