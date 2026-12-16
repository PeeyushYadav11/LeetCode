class Solution {
    public int longestSubarray(int[] nums) {
        int n =  nums.length;
        int prevSubArrayLen = 0;
        int i=0;
        int count =1;

        while(i<n){
            int j=i;
            while(j+1<n && nums[j]<=nums[j+1]){
                j++;
            }
            int currLen = j-i+1;
            //case1: Increase by 1
            
            count = Math.max(count,Math.min(currLen+1,n));

            //case2: explore merging
            if(i>=2){
                boolean changeLeft = (nums[i-2]<=nums[i]);

                boolean changeCurr = (i+1<n) && (nums[i-1]<=nums[i+1]);

                if(changeLeft || changeCurr){
                    count = Math.max(count,prevSubArrayLen+currLen );
                }


            }
            prevSubArrayLen = currLen;
            i=j+1;
        
        

        }
        return count;
        
    }
}