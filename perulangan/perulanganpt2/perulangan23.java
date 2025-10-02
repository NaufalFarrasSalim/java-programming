package perulanganpt2;
import java.util.Scanner; 

public class perulangan23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        System.out.println("Input");
        int n = input.nextInt();

        System.out.println("Output");
        for (int i = 1; i <= n; i++) { 
            for (int j = 1; j <= n; j++) {
                System.out.println("* ");
            }
            System.out.println();
        }
    }
}
    

