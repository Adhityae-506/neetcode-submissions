class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix.length;
        int c = matrix[0].length;

        int left = 0;
        int right =  (r * c) - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;
            int x = mid / c;
            int y = mid % c;
            if(matrix[x][y] == target){
                return true;
            }
            else if(matrix[x][y] > target){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return false;
    }
}
