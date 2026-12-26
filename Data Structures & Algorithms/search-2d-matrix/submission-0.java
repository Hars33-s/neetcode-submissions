class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
    int j= matrix.length;
    int k=matrix[0].length;
     int n=j*k-1;
     int l=0;
     while(l<=n){
        int mid=(n-l)/2+l;
        if(matrix[mid/k][mid%k]==target) return true;
        else if(matrix[mid/k][mid%k]>target){n=mid-1;}
        else l=mid+1;
     }   
     return false;
    }
}
