class Solution {
    public int search(int[] nums, int target) {
        if(nums.length==1 && nums[0]==target) return 0;
        else if (nums.length==1 && nums[0]!=target)return -1;
        int size=nums.length;
        if(nums[0]>nums[size-1]){
            int half;
            int low=0;
            int high=size-1;
            while(high-low!=1){
                int mid=low+(high-low)/2;
                if(nums[mid]>nums[high]){
                    low=mid;
                }
                else high=mid;
            }
            half=high;
            low=0;
            high=size-1;
            int firstHalf=binarySearch(nums,target,low,half-1) ;
            int secondHalf=binarySearch(nums,target,half,size-1);
            if(firstHalf==-1 && secondHalf==-1) return -1;
            else 
                return firstHalf!=-1? firstHalf : secondHalf;
        }
        else{
            return binarySearch(nums,target,0,size-1);
        }
    }

    public int binarySearch(int []nums,int t,int l,int h){
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==t){
                return mid;
            }
            else if(nums[mid]<t){
                l=mid+1;
            }
            else h=mid-1;
        }
        return -1;
    }
}
