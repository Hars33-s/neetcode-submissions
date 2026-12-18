class Solution {
    public boolean hasDuplicate(int[] ar) {
        HashSet<Integer> map=new HashSet<>();
        for(int i=0;i<ar.length;i++){
            if(map.contains(ar[i])){
                return true;
            }
            else {
                map.add(ar[i]);
            }
        }
        return false;   
    }
}