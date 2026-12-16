public class TransferBankPembayaran implements PembayaranStrategy {
    private final String namaBank;

    public TransferBankPembayaran(String namaBank) {
        this.namaBank = namaBank;
    }

    public void bayar(double jumlah) {
        System.out.println("  -> Memproses transfer " + namaBank + " sebesar Rp" + jumlah);
    }

    public String getMetode() { return "Transfer Bank " + namaBank; }
}