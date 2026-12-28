class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] zero=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
            zero[Math.max(0, i-lights[i])]++;
            zero[Math.min(n-1,i+lights[i])+1]--;
            }
        }
        int covered=-1, ans=0, m=0;
        for(int i=0;i<n;i++){
            m+=zero[i];
            if(m==0 && i>covered){
                ans++;
                covered=i+2;
            }
        }
        return ans;
    }
}