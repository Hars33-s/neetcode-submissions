class Solution {
    public int maxArea(int[] heights) {
     if(heights.length==0) return 0;
     int max1=0;
     int i=0;
     int j=heights.length-1;
     while(i<j){
        int dist=0;
        if(heights[i]<heights[j]){
            dist=heights[i]*(j-i);
            max1=Math.max(dist,max1);
            i++;
        }
        else{
            dist=heights[j]*(j-i);
            max1=Math.max(dist,max1);
            j--;  
        }
     }
     return max1;
    }
}
