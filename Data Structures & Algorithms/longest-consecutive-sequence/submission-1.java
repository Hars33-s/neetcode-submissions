class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
     Arrays.sort(nums);
     int ma=1;
     int j=1;
     for(int n=0;n<nums.length-1;n++){
       if(nums[n]==nums[n+1]-1)  {
        j++;
        ma=Math.max(ma,j);
       }
       else if(nums[n]==nums[n+1]) continue; 
       else{j=1;}
       
     }
    return ma;
    }
}
