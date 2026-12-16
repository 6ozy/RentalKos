public class EmailNotifikasi implements Notifikasi {
    public void kirim(String tujuan, String pesan) {
        System.out.println("  [EMAIL -> " + tujuan + "] " + pesan);
    }
}