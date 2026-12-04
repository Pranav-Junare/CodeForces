import java.util.Scanner;

public class Beautiful_Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[5][5];
        int row=0, col=0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                grid[i][j] = sc.nextInt();
                if(grid[i][j]==1){
                    row = i;
                    col=j;
                }
            }
        }

        solve(grid, row, col);
        sc.close();;
    }

    static void solve(int[][]grid, int row, int col){
        System.out.println(Math.abs(row-2)+Math.abs(col-2));
    }
}
