class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
     int n=dist.length;
     int left=1, right=10000000 ;
     if(n-1>=hour) return -1;
     int ans=0;
     while(left<=right){
     double totaltime=0;
        int speed=left+(right-left)/2;
        for(int i=0;i<=n-2;i++){
        totaltime+=Math.ceil((double)dist[i]/speed);
        }
        totaltime+=((double)dist[n-1]/speed);
        if(totaltime<=hour){
            right=speed-1;
            ans=speed;
        }if(totaltime>hour){
            left=speed+1;
        }
      
     }  
     return ans;
    }
}