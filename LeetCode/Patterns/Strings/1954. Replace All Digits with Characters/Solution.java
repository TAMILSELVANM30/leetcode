class Solution {
    public String replaceDigits(String s) {
        char[] A=s.toCharArray();
        for (int i=1;i<A.length;i++){
            if(i%2!=0){
                int m=(A[i-1]-'a')+A[i]-'0';
                A[i]=(char) (m+'a');
            }
        }
        return new String(A);
    }
}