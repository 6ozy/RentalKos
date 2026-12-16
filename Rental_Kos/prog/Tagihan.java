import java.time.LocalDate;

public abstract class Tagihan {
    private static int counter = 0;
    private final String id;
    private final LocalDate tanggalTerbit;
    private final LocalDate jatuhTempo;
    private double jumlah;
    private boolean lunas;

    public Tagihan(double jumlah, LocalDate tanggalTerbit, LocalDate jatuhTempo) {
        this.id = "TGH-" + (++counter);
        setJumlah(jumlah);
        this.tanggalTerbit = tanggalTerbit;
        this.jatuhTempo = jatuhTempo;
        this.lunas = false;
    }

    public String getId() { return id; }
    public LocalDate getTanggalTerbit() { return tanggalTerbit; }
    public LocalDate getJatuhTempo() { return jatuhTempo; }
    public double getJumlah() { return jumlah; }
    public void setJumlah(double jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah tagihan harus > 0");
        this.jumlah = jumlah;
    }
    public boolean isLunas() { return lunas; }
    public void setLunas(boolean lunas) { this.lunas = lunas; }

    public abstract String getJenis();

    public String toString() {
        return id + " [" + getJenis() + "] Rp" + jumlah + (lunas ? " (LUNAS)" : " (BELUM LUNAS)");
    }
}