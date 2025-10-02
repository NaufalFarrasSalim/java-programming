import java.util.Scanner; 

public class perulangan26 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Tinggi piramida");
        int tinggi = input.nextInt();

        System.out.println("Output");
        for (int i = 1; i <= tinggi; i++)  {
            for (int j = i; j <= tinggi; j++) {
                System.out.println(" ");
            }
            for (int k = 1; k <=(1 * 2) - 1; k++) {                
            }
            System.out.println();
        }
    }
    
}
