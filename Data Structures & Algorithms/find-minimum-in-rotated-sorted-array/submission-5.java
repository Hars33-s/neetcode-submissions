class Solution {
    public int findMin(int[] nums) {
     int min=Integer.MAX_VALUE;
     int l=0;
     int h=nums.length-1;
     while(l<=h){
        if (nums[l] < nums[h]) {
                min = Math.min(min, nums[l]);
                break;
            }
        int mid=(h-l)/2+l;
        min=Math.min(min,nums[mid]);
        if(nums[mid]>=nums[l]) {
        
            l=mid+1;
        }
        else{
            h=mid-1;
        }
     }   
     return min;
    }
}
