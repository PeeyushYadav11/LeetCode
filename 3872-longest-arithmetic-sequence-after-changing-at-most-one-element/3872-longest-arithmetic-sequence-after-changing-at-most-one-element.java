class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int result = 3;

        int len =2;
        for(int i=2; i<n; i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                len++;
            }
            else{
                len = 2;
            }
            result = Math.max(result, Math.min(n, len+1));
        }

        for(int i=1; i+1<n; i++){
            int diff =nums[i+1]-nums[i-1];
            if(diff%2!=0){
                continue;
            }
            int a=diff/2;
            if(nums[i]-nums[i-1]==a){
                continue;
            }
            int left = 1;
            for(int j=i-1; j>=1 && nums[j]-nums[j-1]==a; j--){
                left++;
            }
            int right = 1;
            for(int j=i+1; j+1<n && nums[j+1]-nums[j]==a; j++){
                right++;
            }
            result = Math.max(result, left + 1 + right);
        }

        return result;
        
    }
}