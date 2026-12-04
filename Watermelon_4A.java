import java.util.Scanner;

public class Watermelon_4A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        System.out.println(solve(size));
        sc.close();
    }
    static String solve(int size){
        if(size%2==0 && size>2) return "Yes";
        else return "No";
    }
}
