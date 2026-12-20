class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long max=0;
        long min=0;
        for(int i=0;i<n;i++){
            long  maxi=nums[i];
            long mini=nums[i];
            for(int j=i;j<n;j++){
                maxi=(long)Math.max(maxi, nums[j]);
                mini=(long )Math.min(mini,nums[j]);
            max+=maxi;
            min+=mini;
            }
        }
        return (long)max-min;
    }
    
}