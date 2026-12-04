import java.util.Scanner;

public class EvenOdds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long k = sc.nextLong();

        solve(k,n);

        sc.close();
        
    }

    public static void solve(long k, long n){
        long oddCount = (n+1)/2;

        if(k<=oddCount) System.out.println(2*k-1);
        else System.out.println(2*(k-oddCount));
    }
}

//  1 3 5 7 9 2 4 6 8 10
//  1 2 3 4 5 6 7 8 9  0

// oddCount = 11/2 = 5
// k=3, less than oddCount
// 2*3-1= 5
// 2 * (7-5)
// 4
