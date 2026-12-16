package gym.model;

public class BmiRecord {
    private String bmiId;
    private double beratKg;
    private double tinggiCm;
    private double nilaiBmi;
    private String kategori;

    public BmiRecord(String bmiId, double beratKg, double tinggiCm) {
        this.bmiId = bmiId;
        this.beratKg = beratKg;
        this.tinggiCm = tinggiCm;
        this.nilaiBmi = kalkulasiBmi();
        this.kategori = tentukanKategori();
    }

    public double kalkulasiBmi() {
        double tinggiMeter = tinggiCm / 100.0;
        double hasil = beratKg / (tinggiMeter * tinggiMeter);
        return Math.round(hasil * 100.0) / 100.0;
    }

    public String tentukanKategori() {
        if (nilaiBmi < 18.5) return "Kurus";
        if (nilaiBmi < 25.0) return "Normal";
        if (nilaiBmi < 30.0) return "Overweight";
        return "Obesitas";
    }

    public String getBmiId() { return bmiId; }
    public double getNilaiBmi() { return nilaiBmi; }
    public String getKategori() { return kategori; }
}