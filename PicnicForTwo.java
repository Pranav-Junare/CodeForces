import java.util.Scanner;

public class PicnicForTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        int i=0;
        while(i<t){
            // Slices of pie
            int l=sc.nextInt();

            // Ar slices
            int a=sc.nextInt();

            // Br slices
            int b=sc.nextInt();
            ans(l, a, b);
            i++;
        }
        sc.close();
    }
    static void ans(int l, int a, int b){
        int[] slices = new int[l];
        int start = 1;
        
        while(slices[(start * a) % l] != 1){
            int putStrawBerries = (start * a)%l;
            slices[putStrawBerries]++;
            start++;
        }
        
        start = 1;
        while(slices[(start * b) % l] != 2){
            int putBlueBerries = (start * b)%l;
            slices[putBlueBerries]++;
            start++;
        }


        int res = 0;
        for(int i:slices) if(i==2) res++;
        System.out.println(res);
    }
}
