package perpustakaan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Pusat proses bisnis. Menerapkan Design Pattern Singleton.
 * Mengagregasi daftar Item, Anggota, dan Peminjaman (Collection).
 */
public class Perpustakaan {
    private static Perpustakaan instance;

    private final List<Item> daftarItem = new ArrayList<>();
    private final List<Anggota> daftarAnggota = new ArrayList<>();
    private final List<Peminjaman> daftarPeminjaman = new ArrayList<>();
    private Notifier notifier = new NotifikasiKonsol(); // dependency pada interface
    private int counterPinjam = 0;

    private Perpustakaan() { }

    public static Perpustakaan getInstance() {
        if (instance == null) instance = new Perpustakaan();
        return instance;
    }

    public void setNotifier(Notifier notifier) { this.notifier = notifier; }

    // ===== Alur 1: Registrasi anggota & koleksi =====
    public void daftarkanAnggota(Anggota a) {
        if (cariAnggota(a.getId()) != null) throw new PerpustakaanException("ID anggota sudah terdaftar: " + a.getId());
        daftarAnggota.add(a);
        notifier.kirim(a, "Registrasi berhasil sebagai " + a.getTipe() + ".");
    }

    public void tambahItem(Item i) {
        if (cariItem(i.getId()) != null) throw new PerpustakaanException("ID item sudah ada: " + i.getId());
        daftarItem.add(i);
    }

    // ===== Alur 2: Peminjaman =====
    public Peminjaman pinjam(String idAnggota, String idItem, LocalDate tanggal) {
        Anggota a = wajibAnggota(idAnggota);
        Item i = wajibItem(idItem);

        if (a.totalDendaBelumLunas() > 0)
            throw new PerpustakaanException("Anggota masih punya denda Rp" + a.totalDendaBelumLunas() + ", harap lunasi dulu");
        if (a.jumlahPinjamanAktif() >= a.getBatasPinjam())
            throw new PerpustakaanException("Batas pinjam " + a.getTipe() + " (" + a.getBatasPinjam() + ") tercapai");
        if (!i.bisaDipinjam())
            throw new PerpustakaanException("Stok habis: " + i.getJudul());

        i.kurangiStok();
        Peminjaman p = new Peminjaman(String.format("P%03d", ++counterPinjam), a, i, tanggal);
        daftarPeminjaman.add(p);
        a.catatPeminjaman(p);
        notifier.kirim(a, "Meminjam '" + i.getJudul() + "'. Jatuh tempo: " + p.getTglJatuhTempo());
        return p;
    }

    // ===== Alur 3: Pengembalian + denda =====
    public Peminjaman kembalikan(String idPeminjaman, LocalDate tanggal) {
        Peminjaman p = wajibPeminjaman(idPeminjaman);
        p.selesaikan(tanggal);
        p.getItem().tambahStok();

        Denda d = p.getDenda();
        if (d.getJumlah() > 0) {
            notifier.kirim(p.getAnggota(), "Terlambat " + d.getHariTerlambat() + " hari. Denda Rp" + d.getJumlah()
                    + " (" + p.getAnggota().getFineStrategy().namaAturan() + ")");
        } else {
            notifier.kirim(p.getAnggota(), "'" + p.getItem().getJudul() + "' dikembalikan tepat waktu.");
        }
        return p;
    }

    // ===== Alur 4: Pembayaran denda =====
    public long bayarDenda(String idAnggota) {
        Anggota a = wajibAnggota(idAnggota);
        long total = 0;
        for (Peminjaman p : a.getRiwayat()) {
            Denda d = p.getDenda();
            if (d != null && !d.isLunas()) {
                total += d.getJumlah();
                d.bayar();
            }
        }
        if (total == 0) throw new PerpustakaanException("Tidak ada denda yang harus dibayar");
        notifier.kirim(a, "Pembayaran denda Rp" + total + " diterima. Terima kasih.");
        return total;
    }

    // ===== Pencarian & akses data =====
    public Anggota cariAnggota(String id) {
        for (Anggota a : daftarAnggota) if (a.getId().equalsIgnoreCase(id)) return a;
        return null;
    }

    public Item cariItem(String id) {
        for (Item i : daftarItem) if (i.getId().equalsIgnoreCase(id)) return i;
        return null;
    }

    public Peminjaman cariPeminjaman(String id) {
        for (Peminjaman p : daftarPeminjaman) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public List<Item> getDaftarItem() { return List.copyOf(daftarItem); }
    public List<Anggota> getDaftarAnggota() { return List.copyOf(daftarAnggota); }
    public List<Peminjaman> getDaftarPeminjaman() { return List.copyOf(daftarPeminjaman); }

    private Anggota wajibAnggota(String id) {
        Anggota a = cariAnggota(id);
        if (a == null) throw new PerpustakaanException("Anggota tidak ditemukan: " + id);
        return a;
    }

    private Item wajibItem(String id) {
        Item i = cariItem(id);
        if (i == null) throw new PerpustakaanException("Item tidak ditemukan: " + id);
        return i;
    }

    private Peminjaman wajibPeminjaman(String id) {
        Peminjaman p = cariPeminjaman(id);
        if (p == null) throw new PerpustakaanException("Peminjaman tidak ditemukan: " + id);
        return p;
    }
}
