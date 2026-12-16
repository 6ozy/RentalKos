import java.time.LocalDate;

public class WorkOrder {
    private static int counter = 0;
    private final String id;
    private final Keluhan keluhan;
    private final LocalDate tanggalDibuat;
    private String catatanPenyelesaian;
    private boolean selesai;

    public WorkOrder(Keluhan keluhan, LocalDate tanggalDibuat) {
        this.id = "WO-" + (++counter);
        this.keluhan = keluhan;
        this.tanggalDibuat = tanggalDibuat;
        this.selesai = false;
    }

    public String getId() { return id; }
    public Keluhan getKeluhan() { return keluhan; }
    public LocalDate getTanggalDibuat() { return tanggalDibuat; }
    public String getCatatanPenyelesaian() { return catatanPenyelesaian; }
    public boolean isSelesai() { return selesai; }

    public void selesaikan(String catatan) {
        this.catatanPenyelesaian = catatan;
        this.selesai = true;
        this.keluhan.setSelesai(true);
    }

    public String toString() {
        return id + " untuk " + keluhan.getId() + " | " + (selesai ? "SELESAI: " + catatanPenyelesaian : "TERBUKA");
    }
}