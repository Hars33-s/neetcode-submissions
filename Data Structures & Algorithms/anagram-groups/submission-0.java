class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      
      HashMap<String,List<String>> map=new HashMap<>();
      for(int i=0;i<strs.length;i++){
        int[] arr=new int[26];
        char[] ch=strs[i].toCharArray();
        for(char c:ch) arr[c-'a']++;
        String s=Arrays.toString(arr);
        map.putIfAbsent(s,new ArrayList<>());
        map.get(s).add(strs[i]);
      }  
      return new ArrayList<>(map.values());
    }
}
