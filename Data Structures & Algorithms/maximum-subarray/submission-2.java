class Solution {
    public int maxSubArray(int[] nums) {
    int sum=nums[0];
    int tot=0;
    for(int su:nums){
        if(tot < 0) tot=0;
         tot+=su; 
        sum=Math.max(sum,tot);
    }
     return sum;
    }
}
