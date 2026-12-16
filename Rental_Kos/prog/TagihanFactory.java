import java.time.LocalDate;

public class TagihanFactory {
    public static Tagihan buatTagihanSewa(double jumlah, LocalDate terbit, LocalDate tempo, String periode) {
        return new TagihanSewa(jumlah, terbit, tempo, periode);
    }

    public static Tagihan buatTagihanListrik(double jumlah, LocalDate terbit, LocalDate tempo, double kwh) {
        return new TagihanListrik(jumlah, terbit, tempo, kwh);
    }
}