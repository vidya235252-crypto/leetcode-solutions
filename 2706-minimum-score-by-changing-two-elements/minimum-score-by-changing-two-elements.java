class Solution {
    public int minimizeSum(int[] nums) {
        int n=nums.length,a=0,b=0,c=0;
        Arrays.sort(nums);
        a=nums[n-1]-nums[2];
        b=nums[n-2]-nums[1];
        c=nums[n-3]-nums[0];
        return Math.min(a,Math.min(b,c));
    }
}