class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // binary search for 2d matrix
        int rows = matrix.length;
        if (rows == 0) return false;
        int cols = matrix[0].length;
        int last = (rows * cols) - 1;
        
        int first = 0;
        while (first <= last) {
            int mid = first + (last - first) / 2;
            int midRow = mid / cols, midCol = mid % cols;
            int cur = matrix[midRow][midCol];
            if (cur == target) return true;
            if (cur < target) first = mid + 1;
            else last = mid - 1;
        }
        return false;
    }
}
