import java.io.*;
import java.util.ArrayList;

public class ManajemenAktivitas {
    private ArrayList<Aktivitas> daftar = new ArrayList<>();
    private final String FILE = "aktivitas.txt";

    public void tambah(Aktivitas a) {
        daftar.add(a);
        simpanFile();
    }

    public void tampilkanSemua() {
        for (Aktivitas a : daftar) {
            a.tampilkan();
        }
    }

    public void hapus(int id) {
        daftar.removeIf(a -> a.getId() == id);
        simpanFile();
    }

    public void cari(String keyword) {
        for (Aktivitas a : daftar) {
            if (a.getNama().toLowerCase().contains(keyword.toLowerCase())) {
                a.tampilkan();
            }
        }
    }

    public void simpanFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Aktivitas a : daftar) {
                pw.println(a.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file");
        }
    }

    public void loadFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(";");
                if (d[0].equals("BELAJAR")) {
                    daftar.add(new AktivitasBelajar(
                            Integer.parseInt(d[1]), d[2], Integer.parseInt(d[3])
                    ));
                } else if (d[0].equals("OLAHRAGA")) {
                    daftar.add(new AktivitasOlahraga(
                            Integer.parseInt(d[1]), d[2], d[3]
                    ));
                } else if (d[0].equals("HIBURAN")) {
                    daftar.add(new AktivitasHiburan(
                            Integer.parseInt(d[1]), d[2], d[3]
                    ));
                }
            }
        } catch (IOException e) {
            // file belum ada → aman
        }
    }
}
