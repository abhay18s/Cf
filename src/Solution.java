// Abhay Upadhyay (@abhay18s)
import java.io.*;
import java.util.*;

public class Solution {
    static BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
    );
    static StringTokenizer st = new StringTokenizer("");
    static PrintWriter out = new PrintWriter(
            new BufferedWriter(new OutputStreamWriter(System.out))
    );

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }

    static void solve() throws IOException {
        // logic here
    }

    static String next() throws IOException {
        while (!st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) throw new EOFException();
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    static int[] nextIntArray(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = nextInt();
        return a;
    }
}
