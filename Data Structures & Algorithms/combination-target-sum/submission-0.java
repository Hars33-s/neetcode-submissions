class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> list =new ArrayList<>();
        combinationSum(nums,target,new ArrayList<>(),list,0,0);
        return list;
    }
    void combinationSum(int[] nums, int target,List<Integer> arr,List<List<Integer>> ans,int i,int sum){
        if(i == nums.length || sum>target) return;
        if(sum == target ){ 
            // if(ans.contains(arr)) return;
            ans.add(List.copyOf(arr));
            return;
        }
        arr.add(nums[i]);
        combinationSum(nums,target,arr,ans,i,sum+nums[i]);
        arr.removeLast();
        combinationSum(nums,target,arr,ans,i+1,sum);
    }
}
