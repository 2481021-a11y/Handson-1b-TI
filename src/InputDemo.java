import java.util.Scanner;

public class InputDemo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Masukan nama Anda: ");
        String nama = scan.nextLine(); //read integer input

        System.out.println("Masukan umur Anda: ");
        int umur = scan.nextInt(); //read integer input

        System.out.println("Halo " + nama + ", umur Anda " + umur + " tahun.");
    }
}
