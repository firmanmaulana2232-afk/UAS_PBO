package perpustakaan;

import java.util.ArrayList;
import java.util.List;

/** Abstract class: induk semua jenis anggota perpustakaan. */
public abstract class Anggota {
    private final String id;
    private String nama;
    private final List<Peminjaman> riwayat = new ArrayList<>();

    protected Anggota(String id, String nama) {
        if (id == null || id.isBlank()) throw new PerpustakaanException("ID anggota tidak boleh kosong");
        this.id = id;
        setNama(nama);
    }

    public String getId() { return id; }
    public String getNama() { return nama; }

    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) throw new PerpustakaanException("Nama tidak boleh kosong");
        this.nama = nama;
    }

    /** Hanya Perpustakaan/Peminjaman yang mencatat riwayat; akses luar read-only. */
    void catatPeminjaman(Peminjaman p) { riwayat.add(p); }

    public List<Peminjaman> getRiwayat() { return List.copyOf(riwayat); }

    public int jumlahPinjamanAktif() {
        int n = 0;
        for (Peminjaman p : riwayat) if (p.isAktif()) n++;
        return n;
    }

    public long totalDendaBelumLunas() {
        long total = 0;
        for (Peminjaman p : riwayat) {
            if (p.getDenda() != null && !p.getDenda().isLunas()) total += p.getDenda().getJumlah();
        }
        return total;
    }

    /** Method abstract -> dipanggil secara polimorfik. */
    public abstract String getTipe();
    public abstract int getBatasPinjam();
    public abstract FineStrategy getFineStrategy();

    @Override
    public String toString() {
        return String.format("%-6s | %-9s | %-20s | batas pinjam=%d | aktif=%d",
                id, getTipe(), nama, getBatasPinjam(), jumlahPinjamanAktif());
    }
}
