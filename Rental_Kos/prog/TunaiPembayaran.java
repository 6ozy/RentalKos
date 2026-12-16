public class TunaiPembayaran implements PembayaranStrategy {
    public void bayar(double jumlah) {
        System.out.println("  -> Menerima pembayaran tunai sebesar Rp" + jumlah);
    }

    public String getMetode() { return "Tunai"; }
}