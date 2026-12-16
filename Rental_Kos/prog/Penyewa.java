import java.util.ArrayList;
import java.util.List;

public class Penyewa extends Orang {
    private List<KontrakSewa> riwayatSewa = new ArrayList<>();

    public Penyewa(String nama, String noHP, String alamat) {
        super(nama, noHP, alamat);
    }

    public String getPeran() { return "Penyewa"; }

    public List<KontrakSewa> getRiwayatSewa() { return riwayatSewa; }

    void tambahKontrak(KontrakSewa kontrak) { riwayatSewa.add(kontrak); }
}