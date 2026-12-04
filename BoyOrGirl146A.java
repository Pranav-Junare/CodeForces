import java.util.HashSet;
import java.util.Scanner;

public class BoyOrGirl146A {
    static HashSet<Character> set;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        set = new HashSet<>();

        String s = sc.next();
        
        solve(s);
        sc.close();

    }   
    static void solve(String s){
        for(char c: s.toCharArray()){
            set.add(c);
        }
        if(set.size()%2!=0) System.out.println("IGNORE HIM!");
        else System.out.println("CHAT WITH HER!");
    } 
}