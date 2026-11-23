class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max=nums[0],min=nums[0],curmin=nums[0],curmax=nums[0],total=nums[0];
        for(int i=1;i<nums.length;i++){
            curmax=Math.max(curmax+nums[i],nums[i]);
            max=Math.max(max,curmax);
            curmin=Math.min(curmin+nums[i],nums[i]);
            min=Math.min(min,curmin);
            total+=nums[i];
        }
        int circularsum=total-min;
        if(circularsum==0)
        return max;
        return Math.max(max,circularsum);
    }
}