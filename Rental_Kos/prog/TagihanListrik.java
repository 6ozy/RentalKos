import java.time.LocalDate;

public class TagihanListrik extends Tagihan {
    private final double kwh;
    public TagihanListrik(double jumlah, LocalDate terbit, LocalDate tempo, double kwh) {
        super(jumlah, terbit, tempo);
        this.kwh = kwh;
    }
    public double getKwh() { return kwh; }
    public String getJenis() { return "LISTRIK (" + kwh + " kWh)"; }
}