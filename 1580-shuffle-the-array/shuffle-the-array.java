class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res=new int[nums.length];
        int i=0,j=n,k=0;
        while(i<n && j<nums.length){
            res[k]=nums[i];
            k++;
            res[k]=nums[j];
            k++;
            i++;
            j++;
        }
        return res;
    }
}