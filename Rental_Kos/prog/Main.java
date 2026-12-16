import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Notifikasi notif = new EmailNotifikasi();
        KosManager manager = new KosManager(notif);

        // Data
        Pemilik pemilik = new Pemilik("Bu Sari", "0811111111", "Jl. Melati 1", "Kos Melati");
        Penyewa andi = new Penyewa("Andi", "081234567890", "Jl. Mawar 5");
        Penyewa budi = new Penyewa("Budi", "081298765432", "Jl. Kenanga 7");

        Kamar k1 = new Kamar("A1", 1_500_000);
        Kamar k2 = new Kamar("A2", 1_500_000);
        Kamar k3 = new Kamar("B1", 2_000_000);

        manager.tambahKamar(k1);
        manager.tambahKamar(k2);
        manager.tambahKamar(k3);
        manager.tambahPenyewa(andi);
        manager.tambahPenyewa(budi);

        // Polymorphism
        System.out.println("=== Data - Data ===");
        Orang[] semuaOrang = { pemilik, andi, budi };
        for (Orang o : semuaOrang) {
            System.out.println("  " + o.getPeran() + ": " + o.getNama());
        }
        System.out.println();

        // Sewa kamar
        System.out.println("=== 1. Sewa Kamar ===");
        KontrakSewa kontrakAndi = manager.sewaKamar(andi, k1, LocalDate.of(2024, 1, 1), 6);
        System.out.println("  Kontrak dibuat: " + kontrakAndi);
        KontrakSewa kontrakBudi = manager.sewaKamar(budi, k2, LocalDate.of(2024, 2, 1), 3);
        System.out.println("  Kontrak dibuat: " + kontrakBudi);

        // coba sewa kamar keisi error
        try {
            manager.sewaKamar(budi, k1, LocalDate.of(2024, 3, 1), 3);
        } catch (IllegalStateException e) {
            System.out.println("  [!] Ditolak: " + e.getMessage());
        }
        System.out.println();

        // Pembayaran
        System.out.println("=== 2. Tagihan & Pembayaran ===");
        // Tagihan pertama
        Tagihan tagihanSewaAndi = kontrakAndi.getDaftarTagihan().get(0);
        System.out.println("  Tagihan: " + tagihanSewaAndi);

        PembayaranStrategy transfer = new TransferBankPembayaran("BCA");
        manager.bayarTagihan(tagihanSewaAndi, transfer, LocalDate.of(2024, 1, 5));

        // Tagihan listrik
        Tagihan listrikAndi = manager.generateTagihanListrik(kontrakAndi, 80, LocalDate.of(2024, 1, 10));
        System.out.println("  Tagihan: " + listrikAndi);
        PembayaranStrategy tunai = new TunaiPembayaran();
        manager.bayarTagihan(listrikAndi, tunai, LocalDate.of(2024, 1, 12));
        System.out.println();

        // Keluhan
        System.out.println("=== 3. Keluhan & Work Order ===");
        Keluhan keluhan = manager.ajukanKeluhan(andi, k1, "AC tidak dingin", LocalDate.of(2024, 1, 15));
        System.out.println("  Keluhan: " + keluhan);
        WorkOrder wo = manager.getWorkOrderByKeluhan(keluhan);
        System.out.println("  WorkOrder: " + wo);
        manager.selesaikanWorkOrder(wo, "Freon diisi ulang, AC normal kembali");
        System.out.println("  WorkOrder setelah selesai: " + wo);
        System.out.println();

        System.out.println("=== Status Kos ===");
        System.out.println("Total kamar    : " + manager.getDaftarKamar().size());
        System.out.println("Total kontrak  : " + manager.getDaftarKontrak().size());
        System.out.println("Total pembayaran: " + manager.getDaftarPembayaran().size());
        System.out.println("Total work order: " + manager.getDaftarWorkOrder().size());
        System.out.println("\nStatus kamar:");
        for (Kamar k : manager.getDaftarKamar()) {
            System.out.println("  " + k);
        }
        System.out.println("\nDaftar pembayaran:");
        for (Pembayaran p : manager.getDaftarPembayaran()) {
            System.out.println("  " + p);
        }
    }
}