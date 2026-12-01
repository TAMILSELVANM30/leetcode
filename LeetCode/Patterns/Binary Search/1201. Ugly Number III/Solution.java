class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
     int left=1, right=2000000000;
     int ans=0;
     while(left<=right){
        int mid=left+(right-left)/2;

     if(remove_duplicates(mid,a,b,c)>=n){
        right=mid-1;
        ans=mid;
     }if(remove_duplicates(mid,a,b,c)<n){
        left=mid+1;
     }
     
     }
     return ans;
    }
    public static int remove_duplicates(int mid,int  a,int  b, int c){
        int unique= (mid/a+ mid/b+ mid/c)-mid/lcm(a,b)-mid/lcm(a,c)-mid/lcm(b,c)+mid/lcm(a,lcm(b,c));
        return unique;
    }
    public static int lcm(int x, int y){
        long LCM=(long) (x*y)/gcd(x, y);
        return (int)LCM;
    }
    public static int gcd(int a,int b ){
        if(b==0) return a;
        return gcd(b, a%b);
    }
}