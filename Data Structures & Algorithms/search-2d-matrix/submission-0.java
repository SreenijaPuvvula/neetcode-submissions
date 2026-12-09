class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int start, end, mid;

        int m = matrix.length;
    
        for(int row=0; row<m; row++){
            int n = matrix[0].length;
            if(matrix[row][n-1]==target){
               return true;
            }
            else if(matrix[row][n-1]>target){
                start = 0;
                end = n-1;
                while(start<=end){
                    mid = (start+end)/2;
                    if(matrix[row][mid]==target){
                        return true;
                    }
                    else if(matrix[row][mid]<target){
                        start = mid+1;
                    }
                    else{
                        end = mid-1;
                    }
                }
            }
        }
        return false;
    }
}
