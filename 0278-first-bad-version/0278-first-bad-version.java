/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

        return binary(n,1,n);
        
    }

    public int binary(int n,int l ,int h){
        if(l>h){
            return -1;
        }
        
        int mid=l+(h-l)/2;
        if(isBadVersion(mid) && !isBadVersion(mid-1) ){
            return mid;
        }
        if(isBadVersion(mid)){
            return binary(mid,l,mid-1);
        }
        return binary(mid,mid+1,h);
    }
}