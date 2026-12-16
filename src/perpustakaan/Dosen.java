package perpustakaan;

public class Dosen extends Anggota {
    private final String nidn;

    public Dosen(String id, String nama, String nidn) {
        super(id, nama);
        this.nidn = nidn;
    }

    public String getNidn() { return nidn; }

    @Override public String getTipe() { return "Dosen"; }
    @Override public int getBatasPinjam() { return 5; }
    @Override public FineStrategy getFineStrategy() { return new DendaKeringanan(); }
}
