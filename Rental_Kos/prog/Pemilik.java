public class Pemilik extends Orang {
    private String namaKos;

    public Pemilik(String nama, String noHP, String alamat, String namaKos) {
        super(nama, noHP, alamat);
        this.namaKos = namaKos;
    }

    public String getPeran() { return "Pemilik"; }

    public String getNamaKos() { return namaKos; }
    public void setNamaKos(String namaKos) { this.namaKos = namaKos; }
}