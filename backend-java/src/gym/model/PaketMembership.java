package gym.model;

public class PaketMembership {
    private String packageId;
    private String namaPaket;
    private double harga;
    private int durasiHari;

    public PaketMembership(String packageId, String namaPaket, double harga, int durasiHari) {
        this.packageId = packageId;
        this.namaPaket = namaPaket;
        this.harga = harga;
        this.durasiHari = durasiHari;
    }

    public void updateDetailPaket(String namaPaket, double harga, int durasiHari) {
        this.namaPaket = namaPaket;
        this.harga = harga;
        this.durasiHari = durasiHari;
    }

    public String tampilkanDetailPaket() {
        return namaPaket + " (" + durasiHari + " hari) - Rp" + harga;
    }

    public String getPackageId() { return packageId; }
    public String getNamaPaket() { return namaPaket; }
    public double getHarga() { return harga; }
    public int getDurasiHari() { return durasiHari; }
}