/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int s= 0;
        int e = n;

        int mid = s + (e-s) / 2;
        int ans = mid;

        while(s <= e){
            if(isBadVersion(mid)){
                e = mid - 1;
                ans = mid;
            }else{
                s = mid + 1;
            }
            mid =  s + (e-s) / 2;
        }
        return ans;
    }
}