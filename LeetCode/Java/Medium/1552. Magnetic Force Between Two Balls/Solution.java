class Solution {
    public int maxDistance(int[] position, int m) {
         Arrays.sort(position);
         int n=position.length;
        int left=1, right=position[n-1]-position[0], ans=0;
        while(left<=right){
            int gap=left+(right-left)/2;
            if(physics_tight(position, gap, m )){
                ans=gap;
                left=gap+1;
            }else{
                right=gap-1;
            }
        }
        return ans;
    }
    public static boolean physics_tight(int[] position, int gap, int m){
        int putted_balls=1;//because of already first ball is at first place position[0]
        int prev_putted=position[0];
        for(int i=1;i<position.length;i++){
                if(position[i]-prev_putted>=gap){
                    putted_balls++; //becoz of another ball is putted  due to satisfaction of gap 
                    prev_putted=position[i];
                    if(putted_balls==m) return true;
                }
        }
        return false;
    }
}