import java.util.Scanner;

public class perulangan10 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        String jawabanuser = "";

        while (!jawabanuser.equalsIgnoreCase("ya")) {
            System.out.print("Apakah anda yakin ingin keluar? jawab (ya/tidak): ");
            jawabanuser = input.nextLine();
        }
    }
}
