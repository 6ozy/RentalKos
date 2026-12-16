// Abstract
public abstract class Orang {
    private String nama;
    private String noHP;
    private String alamat;

    public Orang(String nama, String noHP, String alamat) {
        setNama(nama);
        setNoHP(noHP);
        setAlamat(alamat);
    }

    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty())
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        this.nama = nama;
    }

    public String getNoHP() { return noHP; }
    public void setNoHP(String noHP) {
        if (noHP == null || noHP.trim().isEmpty())
            throw new IllegalArgumentException("No HP tidak boleh kosong");
        this.noHP = noHP;
    }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    // polymorphism
    public abstract String getPeran();

    public String toString() {
        return getPeran() + "[" + nama + ", " + noHP + "]";
    }
}