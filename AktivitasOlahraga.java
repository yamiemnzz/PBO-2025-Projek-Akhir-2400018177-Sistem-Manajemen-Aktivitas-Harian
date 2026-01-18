public class AktivitasOlahraga extends Aktivitas {
    private String jenis;

    public AktivitasOlahraga(int id, String nama, String jenis) {
        super(id, nama);
        this.jenis = jenis;
    }

    @Override
    public void tampilkan() {
        System.out.println("[Olahraga] ID: " + id +
                ", Nama: " + nama +
                ", Jenis: " + jenis);
    }

    @Override
    public String toFileString() {
        return "OLAHRAGA;" + id + ";" + nama + ";" + jenis;
    }
}
