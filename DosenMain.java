import java.util.Scanner;

public class DosenMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataDosen dd = new DataDosen();
        int pilih = 0;

        do {
            System.out.println("\n=== MENU DATA DOSEN ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Sorting ASC (Termuda ke Tertua)");
            System.out.println("4. Sorting DSC (Tertua ke Termuda)");
            System.out.println("5. Keluar");
            System.out.print("Pilihan: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Kode     : "); String kd = sc.nextLine();
                    System.out.print("Nama     : "); String nm = sc.nextLine();
                    System.out.print("JK (L/P) : "); boolean jk = sc.nextLine().equalsIgnoreCase("L");
                    System.out.print("Usia     : "); int age = sc.nextInt(); sc.nextLine();
                    dd.tambah(new Dosen(kd, nm, jk, age));
                    System.out.println("Data berhasil ditambahkan!");
                    break;
                case 2:
                    dd.tampil();
                    break;
                case 3:
                    dd.SortingASC();
                    System.out.println("Data terurut ASC (Termuda ke Tertua):");
                    dd.tampil();
                    break;
                case 4:
                    dd.sortingDSC();
                    System.out.println("Data terurut DSC (Tertua ke Termuda):");
                    dd.tampil();
                    break;
                case 5:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 5);

        sc.close();
    }
}