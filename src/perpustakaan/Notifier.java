package perpustakaan;

/** Interface 3: kontrak pengirim notifikasi kepada anggota. */
public interface Notifier {
    void kirim(Anggota penerima, String pesan);
}
