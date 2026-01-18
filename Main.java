import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManajemenAktivitas m = new ManajemenAktivitas();
        m.loadFile();

        int pilih, id = 1;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Belajar");
            System.out.println("2. Tambah Olahraga");
            System.out.println("3. Tambah Hiburan");
            System.out.println("4. Tampilkan Semua");
            System.out.println("5. Cari Aktivitas");
            System.out.println("6. Hapus Aktivitas");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama: ");
                    String nb = sc.nextLine();
                    System.out.print("Durasi: ");
                    int d = sc.nextInt();
                    m.tambah(new AktivitasBelajar(id++, nb, d));
                    break;

                case 2:
                    System.out.print("Nama: ");
                    String no = sc.nextLine();
                    System.out.print("Jenis: ");
                    String j = sc.nextLine();
                    m.tambah(new AktivitasOlahraga(id++, no, j));
                    break;

                case 3:
                    System.out.print("Nama: ");
                    String nh = sc.nextLine();
                    System.out.print("Media: ");
                    String md = sc.nextLine();
                    m.tambah(new AktivitasHiburan(id++, nh, md));
                    break;

                case 4:
                    m.tampilkanSemua();
                    break;

                case 5:
                    System.out.print("Cari nama: ");
                    m.cari(sc.nextLine());
                    break;

                case 6:
                    System.out.print("ID hapus: ");
                    m.hapus(sc.nextInt());
                    break;
            }
        } while (pilih != 0);
    }
}
