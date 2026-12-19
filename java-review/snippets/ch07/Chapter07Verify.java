import java.util.Arrays;

public class Chapter07Verify {
    static void printRowColSums(int[][] m) {
        if (m == null || m.length == 0) return;
        for (int r = 0; r < m.length; r++) {
            long rowSum = 0;
            for (int c = 0; c < m[r].length; c++) rowSum += m[r][c];
            System.out.println("Row " + r + " sum = " + rowSum);
        }
        int cols = m[0].length;
        for (int c = 0; c < cols; c++) {
            long colSum = 0;
            for (int r = 0; r < m.length; r++) colSum += m[r][c];
            System.out.println("Col " + c + " sum = " + colSum);
        }
    }

    static int diagonalSumBrute(int[][] m) {
        if (m == null || m.length == 0) return 0;
        int n = m.length, sum = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (i == j || i + j == n - 1) sum += m[i][j];
        return sum;
    }

    static int diagonalSumOptimal(int[][] m) {
        if (m == null || m.length == 0) return 0;
        int n = m.length, sum = 0;
        for (int i = 0; i < n; i++) {
            sum += m[i][i];
            if (i != n - 1 - i) sum += m[i][n - 1 - i];
        }
        return sum;
    }

    static void transposeSquare(int[][] m) {
        if (m == null || m.length <= 1) return;
        for (int i = 0; i < m.length; i++)
            for (int j = i + 1; j < m.length; j++) {
                int tmp = m[i][j]; m[i][j] = m[j][i]; m[j][i] = tmp;
            }
    }

    static int[][] transposeRect(int[][] m) {
        if (m == null || m.length == 0) return new int[0][0];
        int r = m.length, c = m[0].length;
        int[][] res = new int[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[j][i] = m[i][j];
        return res;
    }

    static void printSpiral(int[][] m) {
        if (m == null || m.length == 0) return;
        int top = 0, bottom = m.length - 1, left = 0, right = m[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) System.out.print(m[top][c] + " ");
            top++;
            for (int r = top; r <= bottom; r++) System.out.print(m[r][right] + " ");
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) System.out.print(m[bottom][c] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) System.out.print(m[r][left] + " ");
                left++;
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        printRowColSums(m);
        System.out.println("diag: " + diagonalSumBrute(m) + " / " + diagonalSumOptimal(m));
        System.out.print("spiral: "); printSpiral(m);
        int[][] rect = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("rectT: " + Arrays.deepToString(transposeRect(rect)));
        transposeSquare(m);
        System.out.println("sqT: " + Arrays.deepToString(m));

        // Shallow clone trap
        int[][] orig = {{1, 2}, {3, 4}};
        int[][] shallow = orig.clone();
        shallow[0][0] = 99;
        System.out.println("orig after shallow[0][0]=99: " + Arrays.deepToString(orig));

        // Arrays.fill shared-row trap
        int[][] shared = new int[2][3];
        int[] row = new int[3];
        Arrays.fill(shared, row);
        shared[0][1] = 7;
        System.out.println("shared-row fill: " + Arrays.deepToString(shared));
    }
}
