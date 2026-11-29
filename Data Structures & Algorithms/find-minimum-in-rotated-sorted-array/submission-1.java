class Solution {
    public int findMin(int[] nums) {
        if(nums.length==1)return nums[0];
        if(nums[0]>nums[nums.length-1]){
            int l=0;
            int r=nums.length-1;
            while(r-l!=1){
                int mid=l+(r-l)/2;
                if(nums[mid]>nums[r]){
                    l=mid;
                }
                else r=mid;
            }
            return nums[r];
        }
        else return nums[0];
    }
    
}
