class Solution {
    public int findMin(int[] nums) {
        int l=0;
        int h=nums.length-1;
        int min=Integer.MAX_VALUE;
        int ans=0;
        while(l<=h){
            int m=l+(h-l)/2;
            if(nums[m]<nums[h]){
                h=m;
            }
            else if(nums[m]>nums[h]){
                l=m+1;
            }
            else{
                h--;

            }
        }
        return nums[l];
    }
}