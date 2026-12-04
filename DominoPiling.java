import java.util.Scanner;

public class DominoPiling {
    
    static int maxDominos=0;

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // Get the size of matrix
        int m=sc.nextInt();
        int n=sc.nextInt();

        solve(m, n);
        sc.close();

        // Could have done (m*n)/2, thats it

        System.out.println(maxDominos);
    }
    public static void solve(int m, int n){

        // Initialize the grid and domino
        int[][] grid = new int[m][n];

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(grid[r][c]!=1) 
                    dominoFitting(r,c, grid);
            }
        }
    }
    public static void dominoFitting(int r, int c, int[][]grid){
        if(r<grid.length && r>=0 && c<grid[0].length-1 && c>=0){
            grid[r][c]=1;
            grid[r][c+1]=1;
            maxDominos++;
        }
        else if(r<grid.length-1 && r>=0 && c<grid[0].length && c>=0){
            grid[r][c]=1;
            grid[r+1][c]=1;
            maxDominos++;
        }
    }
}