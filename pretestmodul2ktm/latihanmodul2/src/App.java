import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String nama = "Raden saka";
        int sks = 2;
        double ipk = 4.0;
        boolean isLulus = false;

        System.out.println("Nama : " + nama);
        System.out.println("SKS :" + sks + "dengan IPK : " + ipk);
        System.out.println("apakah saya lulus : " + isLulus);

        int a = 20;
        int b = 10;
        int c = 10;
        int d = 3;
        double hasil = c/d;
        
        

        System.out.println("hasil perkalian 20 dan 10 = " + (a*b));
        System.out.println("hasil pengurangan 20 dan 10 = " + (a-b));
        System.out.println("hasil pembagian 10/3 = " + ((double)c/d));
        System.out.println("hasil pembagian 10/3 = " + hasil);
        System.out.println("modulus = " + (c%d) );

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Tanggal Lahir : ");
        int tanggalLahir = input.nextInt();

        input.nextLine();

        System.out.print("Masukan Nama Lengkap : ");
        String namaLengkap = input.nextLine();

        System.out.print(nama + " " + tanggalLahir);
        input.close();






    }
}
