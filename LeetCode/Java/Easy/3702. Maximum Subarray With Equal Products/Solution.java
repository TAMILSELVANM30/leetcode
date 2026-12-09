class Solution {
    public int maxLength(int[] nums) {
        long maxi=Integer.MIN_VALUE;
        int n=nums.length;
      
        for(int i=0;i<n;i++){
            long prod=1, l=1,g=0;

            for(int j=i;j<n;j++){
                int b=nums[j];
                prod*=b;
                l=lcm(l,b);
                g=gcd(g,b);
                if(prod==l*g){
                    maxi=Math.max(maxi,(long)j-i+1);
                }
            }
        }
        return (int)maxi;
    }
    public static  long gcd(long a, long b){
        if(b==0) return a;

        return gcd(b, a%b);
        
    }
    public static  long lcm(long a, long b){
            return (a*b)/gcd(a,b);

    }
}