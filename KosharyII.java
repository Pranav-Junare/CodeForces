// import java.util.Scanner;

// public class KosharyII {
//     static Boolean[] memo;
//     public static void main(String[] args) {
//         // Use dp as the best solution, need to check if i can reach the solution in the given test
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         for(int i=0;i<t;i++){
//             int x= sc.nextInt();
//             int k= sc.nextInt();
//             solve(x,k);
//         }
//         sc.close();
//     }

//     static void solve(int x, int k){

//         if(k==1) System.out.println(1<=x && x<=3 ? "Yes":"No");
//         else System.out.println(k+1<=x && x<=(3*k)-1 ? "Yes":"No");
//     }
// }














// //     static void solve(int goalPos, int remainingJumps){
// //         memo = new Boolean[goalPos];
// //         boolean res = dp(1,1, goalPos, remainingJumps)||(dp(2,2, goalPos, remainingJumps)||dp(3,3, goalPos, remainingJumps));
// //         System.out.println(res==true ? "Yes":"No");
// //     }
    
// //     static boolean dp(int jumpSize,int currentPos, int goalPos, int remainingJumps){
// //         currentPos+=jumpSize;
// //         if(currentPos>goalPos || remainingJumps ==0 && currentPos!=goalPos) return false;

// //         if(currentPos==goalPos && remainingJumps==0) return true;
// //         if(memo[currentPos]!=null)return memo[currentPos];
// //         remainingJumps--;

// //         switch (jumpSize) {
// //             case 1:
// //                 memo[currentPos] = dp(2, currentPos, goalPos, remainingJumps) || dp(3, currentPos, goalPos, remainingJumps);
// //                 break;
// //             case 2:
// //                 memo[currentPos] = dp(1, currentPos, goalPos, remainingJumps) || dp(3, currentPos, goalPos, remainingJumps);
// //                 break;
// //             case 3:
// //                 memo[currentPos] = dp(2, currentPos, goalPos, remainingJumps) || dp(1, currentPos, goalPos, remainingJumps);
// //                 break;
        
// //             default:
// //                 break;
// //         }
// //         return memo[currentPos];

// //     }
// // }

import java.util.Scanner;

public class KosharyII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long x = sc.nextLong();
            long k = sc.nextLong();

            long min = (3 * k) / 2;
            long max = (5 * k + 1) / 2;

            System.out.println(
                x >= min && x <= max ? "YES" : "NO"
            );
        }

        sc.close();
    }
}