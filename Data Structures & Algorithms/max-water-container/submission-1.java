class Solution {
    public int maxArea(int[] heights) {
     int max1=0;
     int i=0;
     int j=heights.length-1;
     while(i<j){
        int dist=Math.min(heights[i],heights[j])*(j-i);
        max1=Math.max(dist,max1);
        if(heights[i]<heights[j]){
             i++;
        }
        else{
            j--;  
        }
     }
     return max1;
    }
}
