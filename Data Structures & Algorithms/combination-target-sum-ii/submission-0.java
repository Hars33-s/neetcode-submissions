class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(candidates);

        combinationSum(candidates, target, new ArrayList<>(), list, 0, 0);

        return list;
    }

    void combinationSum(int[] nums, int target, List<Integer> arr,
                        List<List<Integer>> ans, int i, int sum) {

        if (sum == target) {
            ans.add(new ArrayList<>(arr));
            return;
        }

        if (i == nums.length || sum > target) return;

        
        arr.add(nums[i]);

        combinationSum(nums, target, arr, ans, i + 1, sum + nums[i]);

        arr.remove(arr.size() - 1);

        
        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }

       
        combinationSum(nums, target, arr, ans, i + 1, sum);
    }
}