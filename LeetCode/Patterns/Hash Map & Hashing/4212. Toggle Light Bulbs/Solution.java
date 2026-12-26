class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==0){
                arr[bulbs.get(i)]++;
            }else if(arr[bulbs.get(i)]>0){
                arr[bulbs.get(i)]--;
            }
        }
        
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0) ans.add(i);
        }
        Collections.sort(ans);
        return ans;
    }
}