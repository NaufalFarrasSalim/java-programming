package perulanganpt2;

import java.util.Scanner;

public class perulangan25 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in); 
        int n = input.nextInt();

        System.out.println("Output");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == i || i == n || j == 1 || j == n || i == j) { 
                    System.out.print("* ");
                } else { 
                    System.out.print(" ");
                }             
            }
            System.out.println();      
        }
    } 
}
