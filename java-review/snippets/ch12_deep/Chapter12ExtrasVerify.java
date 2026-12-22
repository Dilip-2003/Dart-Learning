import java.util.Arrays;

public class Chapter12ExtrasVerify {
    public static void main(String[] args) {
        // 1. All 4 ways to copy a 1D array
        int[] src = {10, 20, 30, 40};
        int[] c1 = new int[src.length];
        for (int i = 0; i < src.length; i++) c1[i] = src[i];       // manual loop
        int[] c2 = src.clone();                                     // clone()
        int[] c3 = Arrays.copyOf(src, src.length);                  // Arrays.copyOf()
        int[] c4 = new int[src.length];
        System.arraycopy(src, 0, c4, 0, src.length);                // System.arraycopy()
        c2[0] = 999;
        System.out.println("1D src[0]=" + src[0] + ", c2[0]=" + c2[0] + ", c3=" + Arrays.toString(c3) + ", c4=" + Arrays.toString(c4));

        // 2. 2D array clone() is SHALLOW (inner rows shared!)
        int[][] m = {{1, 2}, {3, 4}};
        int[][] shallow2D = m.clone();
        shallow2D[0][0] = 777;
        System.out.println("2D shallow clone: m[0][0]=" + m[0][0] + " (SHARED row!)");

        // 3. Proper 2D deep copy (clone each inner row)
        int[][] deep2D = new int[m.length][];
        for (int i = 0; i < m.length; i++) deep2D[i] = m[i].clone();
        deep2D[0][0] = 555;
        System.out.println("2D deep copy: m[0][0]=" + m[0][0] + ", deep2D[0][0]=" + deep2D[0][0]);

        // 4. Null reference reassign vs caller
        StringBuilder sb = new StringBuilder("Hello");
        mutateSb(sb);
        System.out.println("StringBuilder after mutate+reassign: " + sb);
    }

    static void mutateSb(StringBuilder b) {
        b.append(" World");          // mutates Heap object -> visible to caller!
        b = new StringBuilder("X");  // reassigns local copy -> invisible to caller!
    }
}
