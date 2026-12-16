public class Kamar {
    private String nomor;
    private double hargaPerBulan;
    private String status;

    public Kamar(String nomor, double hargaPerBulan) {
        setNomor(nomor);
        setHargaPerBulan(hargaPerBulan);
        this.status = StatusKamar.TERSEDIA;
    }

    public String getNomor() { return nomor; }
    public void setNomor(String nomor) {
        if (nomor == null || nomor.trim().isEmpty())
            throw new IllegalArgumentException("Nomor kamar kosong");
        this.nomor = nomor;
    }

    public double getHargaPerBulan() { return hargaPerBulan; }
    public void setHargaPerBulan(double harga) {
        if (harga <= 0) throw new IllegalArgumentException("Harga harus > 0");
        this.hargaPerBulan = harga;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        if (!StatusKamar.isValid(status))
            throw new IllegalArgumentException("Status kamar tidak valid");
        this.status = status;
    }

    public boolean isTersedia() { return StatusKamar.TERSEDIA.equals(status); }

    public String toString() {
        return "Kamar " + nomor + " (Rp" + hargaPerBulan + "/bulan, " + status + ")";
    }
}