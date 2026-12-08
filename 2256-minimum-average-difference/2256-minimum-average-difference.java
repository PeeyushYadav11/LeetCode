class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n= nums.length;

        //total sum of array
        Long sum =0L;
        for(int i=0; i<n; i++){
            sum =sum + nums[i];
        }

        Long right_sum=0L;
        Long left_sum =0L;

        Long result = Long.MAX_VALUE;
        int idx = -1;

        for(int i=0; i<n; i++){
            left_sum += nums[i];
            right_sum = sum-left_sum;

            int n1 = i+1;
            int n2= n-n1;

            Long left_avg = left_sum/n1;
            Long right_avg = (i==n-1)?0: right_sum/n2;

            long diff = Math.abs(left_avg - right_avg);

            if(result>diff){
                result = diff;
                idx=i;
            }
        }
        return idx;
        
    }
}