import java.util.Arrays;
import java.util.Scanner;

public class Twins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] coins = new int[n];
        int sum=0;
        
        for(int i=0;i<n;i++){
            coins[i]=sc.nextInt();
            sum+=coins[i];
        }
        
        solve(sum, coins);
        
        sc.close();
    }

    // A coins array so that the i have all the coins
    public static void solve(int sum, int[] coins){

        // a+b=sum, so sort the array, iterate from the end and increase the count till a>sum-b
        int res = 0;
        int currSum = 0;

        Arrays.sort(coins);
        
        for(int i=coins.length-1;i>=0;i--){

            currSum+=coins[i];
            sum-=coins[i];
            res++;

            // When to return
            if(currSum> sum){
                System.out.println(res);
                return;
            } 
        }
    }
}
