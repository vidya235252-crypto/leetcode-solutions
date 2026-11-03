class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] res=new int[2];
        for(int i=0;i<nums.length;i++){
            int index=Math.abs(nums[i])-1;
            if(nums[index]>0) nums[index]=-nums[index];
            else res[0]=index+1;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0) nums[i]=-nums[i];
            else res[1]=i+1;
        }
        return res;
    }
}