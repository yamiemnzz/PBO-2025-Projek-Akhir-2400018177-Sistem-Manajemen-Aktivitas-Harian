public class AktivitasHiburan extends Aktivitas {
    private String media;

    public AktivitasHiburan(int id, String nama, String media) {
        super(id, nama);
        this.media = media;
    }

    @Override
    public void tampilkan() {
        System.out.println("[Hiburan] ID: " + id +
                ", Nama: " + nama +
                ", Media: " + media);
    }

    @Override
    public String toFileString() {
        return "HIBURAN;" + id + ";" + nama + ";" + media;
    }
}
