class Solution {
    public int minDeletion(String s, int k) {
      int[] alpha=new int[26];
      int n=s.length();
      for(int i=0;i<n;i++){
        alpha[s.charAt(i)-'a']++;
      }
    //   if(alpha<=k) return 0;
   int  deletion=0;
     Arrays.sort(alpha);
   for(int i=0;i<26-k;i++){
    deletion+=alpha[i];
   }
    return deletion;
    }
}