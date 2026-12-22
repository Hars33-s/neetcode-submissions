
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> list = new ArrayList<>();

        for(int j = 0; j < nums.length - 2; j++) {

            if(j > 0 && nums[j] == nums[j-1]) continue;

            int i = j + 1;
            int n = nums.length - 1;

            while(i < n) {

                int sum = nums[j] + nums[i] + nums[n];

                if(sum == 0) {
                    List<Integer> lst = new ArrayList<>();

                    lst.add(nums[j]);
                    lst.add(nums[i]);
                    lst.add(nums[n]);

                    list.add(lst);

                    i++;
                    n--;

                    while(i < n && nums[i] == nums[i-1]) i++;
                    while(i < n && nums[n] == nums[n+1]) n--;
                }
                else if(sum < 0) {
                    i++;
                }
                else {
                    n--;
                }
            }
        }

        return list;
    }
}
