import java.util.Scanner;

public class Football {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        solve(s);
        sc.close();
    }

    static void solve(String s){

        // If 7 characters match back to back, print "YES" if not "NO"
        int l=0;
        for(int r=0;r<s.length();r++){
            
            // When to move 'l'
            if(s.charAt(r)!=s.charAt(l)){
                l=r;
            }
            
            // Yes case
            if((r-l)+1>=7) {
                System.out.println("YES");
                return;
            }

        }
        System.out.println("NO");
    }
}


// 0 0 1 0 0 1 1 0 1 1  1  1  1  1  1  0  1
// 0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16

// 1 0 0 0 0 0 0 0
// 0 1 2 3 4 5 6 7