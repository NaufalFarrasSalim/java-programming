import java.util.Scanner;

public class perulangan13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int deret = 1;
        int deretsebelumnya = 1; 
        int Penjumlah = 0; 
        System.out.println("Jumlah deret: ");
        int jumlahderet = input.nextInt();

        int i = 1;
        do {
            System.out.println(deret + " ");
            deret = deretsebelumnya + penjumlah;
            penjumlah = deretsebelumnya;
            deretsebelumnya = deret; 
            i++;
        } while (i <=jumlahderet);
    }
}
