import java.util.Scanner;

public class DominoString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0;i<t;i++){
            int lengthOfString = sc.nextInt();
            String str = sc.next();
            solve(lengthOfString, str);
        }
        sc.close();
    }
    static void solve(int lengthOfString, String str){
        // StringBuilder sb= new StringBuilder();

        // // Make all the repeated values to single value
        // for(int i=1;i<lengthOfString;i++){
        //     if (str.charAt(i)==str.charAt(i-1)) {
        //         continue;
        //     }
        //     sb.append(str.charAt(i-1));
        // }
        // // System.out.println(sb.toString());

        // // Now make it such that the value  
        // int res = lengthOfString;
        // for(int i=0;i<lengthOfString-1;i++){
        //    for(int j=0;j<lengthOfString-1;j++){
        //         if(str.charAt(j)!=str.charAt(j+1)) lengthOfString--;
        //    }
        // }
        // System.out.println(lengthOfString);

        int res = 1;
        for(int i=1;i<lengthOfString;i++){
            if(str.charAt(i)==str.charAt(i-1)) res++;
            else break;
        }
        System.out.println(res);
    }
}
