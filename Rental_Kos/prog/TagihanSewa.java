import java.time.LocalDate;

public class TagihanSewa extends Tagihan {
    private final String periode; // "2024-01"
    public TagihanSewa(double jumlah, LocalDate terbit, LocalDate tempo, String periode) {
        super(jumlah, terbit, tempo);
        this.periode = periode;
    }
    public String getPeriode() { return periode; }
    public String getJenis() { return "SEWA " + periode; }
}