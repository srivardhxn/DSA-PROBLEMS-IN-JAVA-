class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int currentsum = 0;
        int maxsum  = nums[0];
        for(int num : nums){
            currentsum = Math.max(num,num+currentsum);
            maxsum = Math.max(currentsum,maxsum);
            if(currentsum<0){
                currentsum = 0;
            }
        }

      return maxsum;      
    }
}