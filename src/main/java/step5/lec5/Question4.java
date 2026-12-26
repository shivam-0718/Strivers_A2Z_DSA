package step5.lec5;

/**
 * Given a 0-indexed n x m matrix mat where no two adjacent cells are equal, find any peak element mat[i][j] and return
 * the array [i, j].
 * A peak element in a 2D grid is an element that is strictly greater than all of its adjacent neighbours to the
 * left, right, top, and bottom.
 *
 * Assume that the entire matrix is surrounded by an outer perimeter with the value -1 in each cell.
 *
 * Note: As there can be many peak values, 1 is given as output if the returned index is a peak number, otherwise 0.
 */
public class Question4 {
    // binary search
    public int[] findPeakGrid(int[][] mat) {
        int n = mat.length, m = mat[0].length;
        int low = 0, high = m - 1;

        while(low <= high) {
            int mid = (low + high) / 2;
            int row = maxEle(mat, n, mid);
            int left = (mid - 1 >= 0) ? mat[row][mid - 1] : Integer.MIN_VALUE;
            int right = (mid + 1 < m) ? mat[row][mid + 1] : Integer.MIN_VALUE;

            if(mat[row][mid] > left && mat[row][mid] > right) {
                return new int[]{row, mid};
            } else if(mat[row][mid] < left) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{-1, -1};
    }

    private int maxEle(int[][] mat, int row, int colNo) {
        int index = -1, maxValue = Integer.MIN_VALUE;
        for(int i = 0; i < row; i++) {
            if(mat[i][colNo] > maxValue) {
                index = i;
                maxValue = mat[i][colNo];
            }
        }
        return index;
    }
    // Time Complexity: O(n * log m)
    // Space Complexity: O(1)

}
