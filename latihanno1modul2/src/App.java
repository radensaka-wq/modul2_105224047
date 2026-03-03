import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner (System.in);

        System.out.print("Masukan Panjang Ruangan : ");
        double panjang = input.nextDouble();

        System.out.print("Masukan Lebar Ruangan : ");
        double lebar = input.nextDouble();

        System.out.print("Masukan Tinggi Ruangan : ");
        double tinggi = input.nextDouble();

        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);

        double literDibutuhkan = Math.ceil(luasDinding / 10);

        System.out.println("Luas permukaan dinding ruangan : " + luasDinding + "m2");
        System.out.println("Jumlah cat dibutuhkan : " + (int)literDibutuhkan + "liter");

        input.close();
    }
}
