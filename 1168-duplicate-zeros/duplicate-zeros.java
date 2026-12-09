class Solution {
    public void duplicateZeros(int[] arr) {
        int n=arr.length;
        int left=0,right=n-1;
        while(left<right){
            if(arr[left]==0){
                while(right>left){
                    arr[right]=arr[right-1];
                    right--;
                }
                left++;
            }
            left++;
            right=n-1;
        }
    }
}