class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int formula = (n*n + n)/2;
        int sum = 0;
        for(int i=0;i<n;i++){
             sum  =sum +  nums[i];
        }
        int ans = formula - sum;
        return ans ;
    }
}
