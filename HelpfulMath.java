import java.util.Arrays;
import java.util.Scanner;

public class HelpfulMath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        solve(s);
        sc.close();
    }
    static void solve(String s){
        int n = s.length();
        
        if(n==1){
            System.out.println(s);
            return;
        }
        

        char[] numberArray= new char[(n/2)+1];
        int counter=0;

        // Numbers only added to array
        for(int i=0;i<s.length();i+=2){
            numberArray[counter] = s.charAt(i);
            counter++;
        }
        
        // for(char c:numberArray) System.out.println(c);
        
        // Now sort
        Arrays.sort(numberArray);

        // for(char c:numberArray) System.out.println(c);

        // Now we have the sorted array, use a StringBuilder and make and + till the value is less than numberArray.length
        StringBuilder res = new StringBuilder("");
        for(int i=0;i<numberArray.length-1;i++){
            res.append(numberArray[i]).append("+");
        }
        res.append(numberArray[numberArray.length-1]);
        System.out.println(res);
    }

}
