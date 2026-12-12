class Solution {
    public long maxProduct(int[] nums) {
        int max_element = Integer.MIN_VALUE;
        int second_max = Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++){
            if(Math.abs(nums[i])>=max_element){
                second_max = max_element;
                max_element = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>second_max){
                second_max = Math.abs(nums[i]);
            }
        }


        return (long) max_element * second_max * 100000 ;
        
    }
}