import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class KosManager {
    private final List<Kamar> daftarKamar = new ArrayList<>();
    private final List<Penyewa> daftarPenyewa = new ArrayList<>();
    private final List<KontrakSewa> daftarKontrak = new ArrayList<>();
    private final List<Keluhan> daftarKeluhan = new ArrayList<>();
    private final List<WorkOrder> daftarWorkOrder = new ArrayList<>();
    private final List<Pembayaran> daftarPembayaran = new ArrayList<>();
    private final Notifikasi notifikasi;

    public KosManager(Notifikasi notifikasi) {
        this.notifikasi = notifikasi;
    }

    public void tambahKamar(Kamar kamar) { daftarKamar.add(kamar); }
    public void tambahPenyewa(Penyewa penyewa) { daftarPenyewa.add(penyewa); }

    public List<Kamar> getDaftarKamar() { return daftarKamar; }
    public List<Penyewa> getDaftarPenyewa() { return daftarPenyewa; }
    public List<KontrakSewa> getDaftarKontrak() { return daftarKontrak; }
    public List<Keluhan> getDaftarKeluhan() { return daftarKeluhan; }
    public List<WorkOrder> getDaftarWorkOrder() { return daftarWorkOrder; }
    public List<Pembayaran> getDaftarPembayaran() { return daftarPembayaran; }

    // Sewakamar
    public KontrakSewa sewaKamar(Penyewa penyewa, Kamar kamar, LocalDate mulai, int durasiBulan) {
        if (!kamar.isTersedia()) {
            throw new IllegalStateException("Kamar " + kamar.getNomor() + " tidak tersedia");
        }
        LocalDate selesai = mulai.plusMonths(durasiBulan);
        KontrakSewa kontrak = new KontrakSewa(penyewa, kamar, mulai, selesai);
        kamar.setStatus(StatusKamar.TERISI);
        penyewa.tambahKontrak(kontrak);

        // tagihan sewa pertama
        Tagihan tagihanPertama = TagihanFactory.buatTagihanSewa(
                kamar.getHargaPerBulan(), mulai, mulai.plusDays(7), mulai.toString().substring(0, 7));
        kontrak.tambahTagihan(tagihanPertama);
        daftarKontrak.add(kontrak);

        notifikasi.kirim(penyewa.getNoHP(),
                "Kontrak " + kontrak.getId() + " dibuat untuk kamar " + kamar.getNomor()
                        + ". Tagihan pertama " + tagihanPertama.getId() + " Rp" + tagihanPertama.getJumlah());

        return kontrak;
    }

    // Tagihan&pembayaran 
    public Tagihan generateTagihanListrik(KontrakSewa kontrak, double kwh, LocalDate terbit) {
        double tarif = 1500; // Rp per kWh
        Tagihan t = TagihanFactory.buatTagihanListrik(kwh * tarif, terbit, terbit.plusDays(7), kwh);
        kontrak.tambahTagihan(t);
        notifikasi.kirim(kontrak.getPenyewa().getNoHP(),
                "Tagihan listrik " + t.getId() + " terbit Rp" + t.getJumlah());
        return t;
    }

    public Pembayaran bayarTagihan(Tagihan tagihan, PembayaranStrategy strategy, LocalDate tanggalBayar) {
        if (tagihan.isLunas()) throw new IllegalStateException("Tagihan sudah lunas");

        // Strategy
        strategy.bayar(tagihan.getJumlah());
        tagihan.setLunas(true);
        Pembayaran p = new Pembayaran(tagihan, tagihan.getJumlah(), tanggalBayar, strategy.getMetode());
        daftarPembayaran.add(p);

        notifikasi.kirim("admin", "Pembayaran " + p.getId() + " untuk " + tagihan.getId()
                + " via " + strategy.getMetode() + " berhasil.");
        return p;
    }

    // Keluhan
    public Keluhan ajukanKeluhan(Penyewa penyewa, Kamar kamar, String deskripsi, LocalDate tanggal) {
        Keluhan keluhan = new Keluhan(penyewa, kamar, deskripsi, tanggal);
        daftarKeluhan.add(keluhan);
        WorkOrder wo = new WorkOrder(keluhan, tanggal);
        daftarWorkOrder.add(wo);
        notifikasi.kirim("admin", "Keluhan baru " + keluhan.getId() + " -> Work Order " + wo.getId());
        return keluhan;
    }

    public WorkOrder getWorkOrderByKeluhan(Keluhan keluhan) {
        return daftarWorkOrder.stream()
                .filter(w -> w.getKeluhan().getId().equals(keluhan.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("WorkOrder tidak ditemukan"));
    }

    public void selesaikanWorkOrder(WorkOrder wo, String catatan) {
        wo.selesaikan(catatan);
        notifikasi.kirim(wo.getKeluhan().getPenyewa().getNoHP(),
                "Keluhan " + wo.getKeluhan().getId() + " sudah ditangani: " + catatan);
    }
}