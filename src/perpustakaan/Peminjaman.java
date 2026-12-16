package perpustakaan;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Transaksi peminjaman: menghubungkan Anggota dan Item (association). */
public class Peminjaman {
    private final String id;
    private final Anggota anggota;
    private final Item item;
    private final LocalDate tglPinjam;
    private final LocalDate tglJatuhTempo;
    private LocalDate tglKembali;
    private Denda denda; // composition: hidup-mati bersama Peminjaman

    Peminjaman(String id, Anggota anggota, Item item, LocalDate tglPinjam) {
        this.id = id;
        this.anggota = anggota;
        this.item = item;
        this.tglPinjam = tglPinjam;
        this.tglJatuhTempo = tglPinjam.plusDays(item.getMasaPinjamHari());
    }

    /** Menyelesaikan peminjaman; denda dihitung lewat Strategy milik anggota (dynamic dispatch). */
    void selesaikan(LocalDate tanggal) {
        if (!isAktif()) throw new PerpustakaanException("Peminjaman " + id + " sudah dikembalikan");
        this.tglKembali = tanggal;
        int terlambat = (int) Math.max(0, ChronoUnit.DAYS.between(tglJatuhTempo, tanggal));
        FineStrategy strategi = anggota.getFineStrategy();
        this.denda = new Denda(strategi.hitung(terlambat, item), terlambat);
    }

    public boolean isAktif() { return tglKembali == null; }
    public String getId() { return id; }
    public Anggota getAnggota() { return anggota; }
    public Item getItem() { return item; }
    public LocalDate getTglPinjam() { return tglPinjam; }
    public LocalDate getTglJatuhTempo() { return tglJatuhTempo; }
    public LocalDate getTglKembali() { return tglKembali; }
    public Denda getDenda() { return denda; }

    @Override
    public String toString() {
        String status = isAktif() ? "DIPINJAM" : "KEMBALI " + tglKembali;
        return String.format("%-6s | %-18s | %-24s | pinjam %s | tempo %s | %s",
                id, anggota.getNama(), item.getJudul(), tglPinjam, tglJatuhTempo, status);
    }
}
