public class Dosen {
    String kode;
    String nama;
    boolean jenisKelamin; // true = L, false = P
    int usia;

    Dosen(String kd, String name, boolean jk, int age) {
        kode         = kd;
        nama         = name;
        jenisKelamin = jk;
        usia         = age;
    }

    void tampil() {
        System.out.println("Kode  : " + kode);
        System.out.println("Nama  : " + nama);
        System.out.println("JK    : " + (jenisKelamin ? "L" : "P"));
        System.out.println("Usia  : " + usia);
        System.out.println("------------------------------");
    }
}