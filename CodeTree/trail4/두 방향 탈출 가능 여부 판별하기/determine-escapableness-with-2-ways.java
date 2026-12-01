import java.util.Scanner;
public class Main {
    static int[] dx = new int[] {1, 0};
    static int[] dy = new int[] {0, 1}; 
    static int n, m;
    static int[][] grid;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();
        // Please write your code here.
        dfs(0, 0);

        if(grid[n - 1][m - 1] != 0) {
            System.out.print(0);
        } else {
            System.out.print(1);
        }
    }

    static void dfs(int x, int y) {
        for(int i = 0; i < 2; i++) {
            int nX = x + dx[i];
            int nY = y + dy[i];
            if(nX < n && nY < m && nX >= 0 && nY >= 0 && grid[nX][nY] != 0) {
                grid[nX][nY] = 0;
                dfs(nX, nY);
            }
        }
    }
}