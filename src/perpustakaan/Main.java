package perpustakaan;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Program utama (console).
 * Jalankan tanpa argumen -> menu interaktif.
 * Jalankan dengan argumen "demo" -> skenario pengujian otomatis.
 */
public class Main {
    private static final Perpustakaan lib = Perpustakaan.getInstance();

    public static void main(String[] args) {
        isiDataAwal();
        if (args.length > 0 && args[0].equalsIgnoreCase("demo")) {
            jalankanDemo();
        } else {
            menu();
        }
    }

    private static void isiDataAwal() {
        lib.tambahItem(new Buku("B001", "Pemrograman Java Dasar", "Budi Raharjo", 2));
        lib.tambahItem(new Buku("B002", "Struktur Data", "Rinaldi Munir", 1));
        lib.tambahItem(new Majalah("M001", "Tech Monthly", "Nov 2026", 3));
        lib.tambahItem(new DVD("D001", "Dokumenter Alam Indonesia", 90, 1));
        lib.daftarkanAnggota(new Mahasiswa("A001", "Andi", "2026001"));
        lib.daftarkanAnggota(new Dosen("A002", "Bu Sari", "0011223344"));
    }

    // ===================== DEMO / PENGUJIAN =====================
    private static void jalankanDemo() {
        LocalDate t0 = LocalDate.of(2026, 12, 1);

        judul("Skenario 1: Peminjaman normal & kembali tepat waktu");
        Peminjaman p1 = lib.pinjam("A001", "B001", t0);
        lib.kembalikan(p1.getId(), t0.plusDays(5));

        judul("Skenario 2: Polymorphism - telat 10 hari, Mahasiswa vs Dosen (item sama)");
        Peminjaman p2 = lib.pinjam("A001", "B002", t0);
        Peminjaman p3 = lib.pinjam("A002", "M001", t0);
        lib.kembalikan(p2.getId(), t0.plusDays(17)); // Buku: tempo 7 hari, telat 10 hari
        lib.kembalikan(p3.getId(), t0.plusDays(13)); // Majalah: tempo 3 hari, telat 10 hari

        judul("Skenario 3: Pinjam ditolak karena masih ada denda");
        coba(() -> lib.pinjam("A001", "B001", t0.plusDays(18)));

        judul("Skenario 4: Bayar denda lalu pinjam lagi");
        lib.bayarDenda("A001");
        lib.pinjam("A001", "B001", t0.plusDays(18));

        judul("Skenario 5: Stok habis / batas pinjam");
        lib.bayarDenda("A002"); // Bu Sari melunasi denda dulu
        lib.pinjam("A002", "D001", t0);
        coba(() -> lib.pinjam("A001", "D001", t0)); // stok DVD 0
        lib.pinjam("A001", "M001", t0);
        lib.pinjam("A001", "B002", t0);
        coba(() -> lib.pinjam("A001", "M001", t0)); // batas mahasiswa 3

        judul("Skenario 6: Validasi encapsulation (stok negatif)");
        coba(() -> lib.cariItem("B001").setStok(-5));

        judul("Daftar anggota (polymorphic toString/getBatasPinjam)");
        for (Anggota a : lib.getDaftarAnggota()) System.out.println("  " + a);
        judul("Daftar transaksi");
        for (Peminjaman p : lib.getDaftarPeminjaman()) System.out.println("  " + p);
    }

    private static void judul(String s) { System.out.println("\n=== " + s + " ==="); }

    private static void coba(Runnable r) {
        try { r.run(); }
        catch (PerpustakaanException e) { System.out.println("  [DITOLAK] " + e.getMessage()); }
    }

    // ===================== MENU INTERAKTIF =====================
    private static void menu() {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== SISTEM PERPUSTAKAAN =====");
            System.out.println("1. Lihat koleksi");
            System.out.println("2. Lihat anggota");
            System.out.println("3. Daftar anggota baru");
            System.out.println("4. Pinjam item");
            System.out.println("5. Kembalikan item");
            System.out.println("6. Bayar denda");
            System.out.println("7. Lihat transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            if (!in.hasNextLine()) return;
            String pilih = in.nextLine().trim();
            try {
                switch (pilih) {
                    case "1" -> lib.getDaftarItem().forEach(i -> System.out.println("  " + i));
                    case "2" -> lib.getDaftarAnggota().forEach(a -> System.out.println("  " + a));
                    case "3" -> daftarBaru(in);
                    case "4" -> {
                        String a = tanya(in, "ID anggota: ");
                        String i = tanya(in, "ID item: ");
                        Peminjaman p = lib.pinjam(a, i, tanggal(in, "Tanggal pinjam"));
                        System.out.println("  Berhasil. ID transaksi: " + p.getId());
                    }
                    case "5" -> lib.kembalikan(tanya(in, "ID peminjaman: "), tanggal(in, "Tanggal kembali"));
                    case "6" -> System.out.println("  Total dibayar: Rp" + lib.bayarDenda(tanya(in, "ID anggota: ")));
                    case "7" -> lib.getDaftarPeminjaman().forEach(p -> System.out.println("  " + p));
                    case "0" -> { System.out.println("Sampai jumpa!"); return; }
                    default -> System.out.println("  Pilihan tidak valid.");
                }
            } catch (PerpustakaanException e) {
                System.out.println("  [ERROR] " + e.getMessage());
            }
        }
    }

    private static void daftarBaru(Scanner in) {
        String tipe = tanya(in, "Tipe (1=Mahasiswa, 2=Dosen): ");
        String id = tanya(in, "ID anggota: ");
        String nama = tanya(in, "Nama: ");
        if (tipe.equals("1")) lib.daftarkanAnggota(new Mahasiswa(id, nama, tanya(in, "NIM: ")));
        else if (tipe.equals("2")) lib.daftarkanAnggota(new Dosen(id, nama, tanya(in, "NIDN: ")));
        else System.out.println("  Tipe tidak valid.");
    }

    private static String tanya(Scanner in, String label) {
        System.out.print(label);
        return in.hasNextLine() ? in.nextLine().trim() : "";
    }

    private static LocalDate tanggal(Scanner in, String label) {
        String s = tanya(in, label + " (yyyy-MM-dd, kosong = hari ini): ");
        if (s.isEmpty()) return LocalDate.now();
        try { return LocalDate.parse(s); }
        catch (DateTimeParseException e) { throw new PerpustakaanException("Format tanggal salah"); }
    }
}
