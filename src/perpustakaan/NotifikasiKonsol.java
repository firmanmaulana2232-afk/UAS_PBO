package perpustakaan;

/** Implementasi Notifier yang mencetak notifikasi ke konsol. */
public class NotifikasiKonsol implements Notifier {
    @Override
    public void kirim(Anggota penerima, String pesan) {
        System.out.println("  [NOTIF -> " + penerima.getNama() + "] " + pesan);
    }
}
