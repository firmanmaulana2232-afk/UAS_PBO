package perpustakaan;

public class Mahasiswa extends Anggota {
    private final String nim;

    public Mahasiswa(String id, String nama, String nim) {
        super(id, nama);
        this.nim = nim;
    }

    public String getNim() { return nim; }

    @Override public String getTipe() { return "Mahasiswa"; }
    @Override public int getBatasPinjam() { return 3; }
    @Override public FineStrategy getFineStrategy() { return new DendaStandar(); }
}
