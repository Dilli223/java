import java.util.*;

public class pattern8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  // Input size

        for (int i = 1; i <n; i++) {
            for (int j = i; j <=n; j++) {
                System.out.print(" ");
            }
            for(int k=1;k<i;k++){
                System.out.print("*");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();  // Move to the next line
        }
        
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(" ");
            }
            for(int k=i;k<n;k++){
                System.out.print("*");
            }
            for(int k=i;k<=n;k++){
                System.out.print("*");
            }
            System.out.println();  // Move to th
        }
    }
}
