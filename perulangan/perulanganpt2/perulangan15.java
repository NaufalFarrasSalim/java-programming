package perulanganpt2;
import java.util.Scanner; 

public class perulangan15 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        while (true) { 
            System.out.println("Ketikkan angka berapapun (Kecuali 0): ");
            int angka = input.nextInt();

            if (angka == 0) {
                break;
            }
        }
    }
}
