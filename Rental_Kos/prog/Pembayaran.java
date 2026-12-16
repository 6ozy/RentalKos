import java.time.LocalDate;

public class Pembayaran {
    private static int counter = 0;
    private final String id;
    private final Tagihan tagihan;
    private final double jumlah;
    private final LocalDate tanggalBayar;
    private final String metode;

    public Pembayaran(Tagihan tagihan, double jumlah, LocalDate tanggalBayar, String metode) {
        this.id = "PAY-" + (++counter);
        this.tagihan = tagihan;
        this.jumlah = jumlah;
        this.tanggalBayar = tanggalBayar;
        this.metode = metode;
    }

    public String getId() { return id; }
    public Tagihan getTagihan() { return tagihan; }
    public double getJumlah() { return jumlah; }
    public LocalDate getTanggalBayar() { return tanggalBayar; }
    public String getMetode() { return metode; }

    public String toString() {
        return id + " | " + metode + " | Rp" + jumlah + " | " + tanggalBayar;
    }
}