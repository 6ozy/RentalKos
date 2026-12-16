import java.time.LocalDate;

public class Keluhan {
    private static int counter = 0;
    private final String id;
    private final Penyewa penyewa;
    private final Kamar kamar;
    private final String deskripsi;
    private final LocalDate tanggal;
    private boolean selesai;

    public Keluhan(Penyewa penyewa, Kamar kamar, String deskripsi, LocalDate tanggal) {
        this.id = "KLH-" + (++counter);
        this.penyewa = penyewa;
        this.kamar = kamar;
        this.deskripsi = deskripsi;
        this.tanggal = tanggal;
        this.selesai = false;
    }

    public String getId() { return id; }
    public Penyewa getPenyewa() { return penyewa; }
    public Kamar getKamar() { return kamar; }
    public String getDeskripsi() { return deskripsi; }
    public LocalDate getTanggal() { return tanggal; }
    public boolean isSelesai() { return selesai; }
    public void setSelesai(boolean selesai) { this.selesai = selesai; }

    public String toString() {
        return id + " | Kamar " + kamar.getNomor() + " | " + deskripsi + " | " + (selesai ? "SELESAI" : "TERBUKA");
    }
}