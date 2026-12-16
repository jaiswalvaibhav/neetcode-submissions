class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // this 2 matrix can be cosidered as a 1 D list if we combine the indexes to sync in from (0,0) as 0 to (m,n) as m*n + n
        // generalising the index (i,j) as (i*n + j)
        int m = matrix.length, n = matrix[0].length;
        int l = 0, r = (m-1)*n + (n-1), mid;

        // mid is a coordinate on the matrix who's i and j form (i*n + j)
        while(l<=r){
            mid = (l+r)/2;
            int val = matrix[mid/n][mid%n];
            if(val==target){
                return true;
            }
            else if(val<target){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }

        return false;
    }
}
