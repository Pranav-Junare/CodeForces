import java.util.Scanner;

public class PetyaAndStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();

        solve(a,b);

        sc.close();
    }
    static void solve(String a, String b){
        int res = a.compareToIgnoreCase(b);
        if(res==0) System.out.println(0);
        else if(res<0) System.out.println(-1);
        else System.out.println(1);
    }
}