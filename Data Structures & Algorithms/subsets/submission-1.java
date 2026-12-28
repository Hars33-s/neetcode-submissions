class Solution {
    public List<List<Integer>> subsets(int[] nums) {
      if(nums.length==0) return new ArrayList<>();
      List<List<Integer>> lst=new ArrayList();
      subsets(nums,0,new ArrayList<>(),lst);
      return lst;
    }
    public void subsets(int[] nums,int i,List<Integer> arr,List<List<Integer>> ans) {
        if( i ==nums.length )  {
            ans.add(List.copyOf( arr));
            return;
        }
        arr.add(nums[i]);
        subsets(nums,i+1,arr,ans);
        arr.remove(arr.size()-1);
        subsets(nums,i+1,arr,ans);
    }
}
