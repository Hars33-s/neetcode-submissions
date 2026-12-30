class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
      List<List<Integer>>  list=new ArrayList<>();
      Arrays.sort(nums);
      subset(nums,0,list,new ArrayList<>());
      return list;
          }
    void subset(int[] nums,int i,List<List<Integer>> lst,List<Integer> arr){
        if( i== nums.length )  {
            lst.add(List.copyOf(arr));
            return ;
        }
        arr.add(nums[i]);
        subset(nums,i+1,lst,arr);
        arr.removeLast();
        while( i+1<nums.length && nums[i]==nums[i+1]){
            i++;
        }
        subset(nums,i+1,lst,arr);
    }
}
