/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    //versionControl is a parent class 
    //solutoin is child class 
    // version control has the property of boolean that return true or false
    //we check it by using isBadVersion(version) and use binary serach to find teh first bad version 
 d   public int firstBadVersion(int n) {
        int left=0, right=n;
        int ans=0;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(isBadVersion(mid)){
                right=mid-1;
                ans=mid;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }
}