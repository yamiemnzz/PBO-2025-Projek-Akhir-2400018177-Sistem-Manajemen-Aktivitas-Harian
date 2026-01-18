public class AktivitasBelajar extends Aktivitas {
    private int durasi;

    public AktivitasBelajar(int id, String nama, int durasi) {
        super(id, nama);
        this.durasi = durasi;
    }

    @Override
    public void tampilkan() {
        System.out.println("[Belajar] ID: " + id +
                ", Nama: " + nama +
                ", Durasi: " + durasi + " menit");
    }

    @Override
    public String toFileString() {
        return "BELAJAR;" + id + ";" + nama + ";" + durasi;
    }
}
