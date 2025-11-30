import java.util.Scanner;
import java.io.IOException;

public class Q2 {

    
    public static void dfsHelper(int am[][], int curr, boolean visited[]) {
        System.out.print(curr + " ");
        visited[curr] = true;

        for (int i = 0; i < am.length; i++) {
            if (am[curr][i] == 1 && !visited[i]) {
                dfsHelper(am, i, visited);
            }
        }
    }

    
    public static void dfstraversal(int am[][]) {
        boolean visited[] = new boolean[am.length];

        for (int start = 0; start < am.length; start++) {
            if (!visited[start]) {
                dfsHelper(am, start, visited);
            }
        }
    }

    public static void main(String[] args) throws NumberFormatException, IOException {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int e = sc.nextInt();

        int am[][] = new int[n][n];

        for (int i = 0; i < e; i++) {
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            am[v1][v2] = 1;
            am[v2][v1] = 1;
        }

        dfstraversal(am);
        sc.close();
    }
}
