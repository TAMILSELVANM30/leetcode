class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length, ans=0;
        if((long) m*k>n) return -1;
        int left=Integer.MAX_VALUE, right=Integer.MIN_VALUE;
        for(int i:bloomDay){
            left=Math.min(left, i);
            right=Math.max(right, i);
        }
        while(left<=right){
           int mid=left+(right-left)/2;
           int bouq= bouquet(mid, bloomDay, k);
             
            if(bouq>=m){
                right=mid-1;
                ans=mid;
            } 
            else left=mid+1;
        }
        return ans;
    }
    public static int bouquet(int mid, int [] bloomDay, int k){
        int bouq_count=0, flower_count=0;
        for(int i:bloomDay){
            if(i<=mid){
                flower_count++;
                if(flower_count==k){
                    bouq_count++;
                    flower_count=0;
                } 
            }else flower_count=0;
           

        }
        return bouq_count;
    } 
}

