import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class KontrakSewa {
    private static int counter = 0;
    private final String id;
    private final Penyewa penyewa;
    private final Kamar kamar;
    private final LocalDate tanggalMulai;
    private final LocalDate tanggalSelesai;
    // Composition
    private final List<Tagihan> daftarTagihan = new ArrayList<>();

    public KontrakSewa(Penyewa penyewa, Kamar kamar, LocalDate tanggalMulai, LocalDate tanggalSelesai) {
        if (tanggalSelesai.isBefore(tanggalMulai)) throw new IllegalArgumentException("Tanggal selesai < mulai");
        this.id = "KTR-" + (++counter);
        this.penyewa = penyewa;
        this.kamar = kamar;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
    }

    public String getId() { return id; }
    public Penyewa getPenyewa() { return penyewa; }
    public Kamar getKamar() { return kamar; }
    public LocalDate getTanggalMulai() { return tanggalMulai; }
    public LocalDate getTanggalSelesai() { return tanggalSelesai; }
    public List<Tagihan> getDaftarTagihan() { return daftarTagihan; }

    void tambahTagihan(Tagihan t) { daftarTagihan.add(t); }

    public double totalTagihanBelumLunas() {
        return daftarTagihan.stream().filter(t -> !t.isLunas()).mapToDouble(Tagihan::getJumlah).sum();
    }

    public String toString() {
        return id + " | " + penyewa.getNama() + " | " + kamar.getNomor()
                + " | " + tanggalMulai + " s/d " + tanggalSelesai;
    }
}