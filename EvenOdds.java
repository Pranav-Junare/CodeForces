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
        // long[] numbersArray = new long[n];
        
        // // Fill the starting index with odd numbers
        // int counter=0;
        // for(int i=1;i<=n;i+=2){
        //     numbersArray[counter]=i;
        //     counter++;
        // }
        // for(int i=2;i<=n;i+=2){
        //     numbersArray[counter]=i;
        //     counter++;
        // }

        // // Works correctly
        // // for(int numberArra:numbersArray)System.out.println(numberArra);

        // System.out.println(numbersArray[k-1]);

        // Better iterate it directly on the number

        long counter = 0;


        for(long i=1;i<=n;i+=2){
            counter++;            
            if(counter==k){
                System.out.println(i);
                return;
            }
        }
        
        for(long i=2;i<=n;i+=2){
            counter++;            
            if(counter==k){
                System.out.println(i);
                return;
            }
        }
    }
}
