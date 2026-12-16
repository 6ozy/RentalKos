public final class StatusKamar {
    public static final String TERSEDIA = "TERSEDIA";
    public static final String TERISI = "TERISI";
    public static final String MAINTENANCE = "MAINTENANCE";

    private StatusKamar() {
    }

    public static boolean isValid(String status) {
        return TERSEDIA.equals(status) || TERISI.equals(status) || MAINTENANCE.equals(status);
    }
}