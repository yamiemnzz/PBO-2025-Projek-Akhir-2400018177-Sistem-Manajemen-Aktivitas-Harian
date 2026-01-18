public abstract class Aktivitas {
    protected int id;
    protected String nama;


    public Aktivitas(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }



    public abstract void tampilkan();
    public abstract String toFileString();
}
