package gym.model;

public class PersonalCoach extends Pengguna {
    private String spesialisasi;
    private String bio;
    private double biayaCoach;
    private String ketersediaan;

    public PersonalCoach(
            String coachId,
            String namaCoach,
            String email,
            String password,
            String spesialisasi,
            String bio,
            double biayaCoach,
            String ketersediaan
    ) {
        super(coachId, namaCoach, email, password, "PERSONAL_COACH");
        this.spesialisasi = spesialisasi;
        this.bio = bio;
        this.biayaCoach = biayaCoach;
        this.ketersediaan = ketersediaan;
    }

    public void bimbingMember(Member member, SesiBimbingan sesi, String catatanTambahan) {
        sesi.tambahCatatan(catatanTambahan);
    }

    public void updateKetersediaan(String statusBaru) {
        this.ketersediaan = statusBaru;
    }

    public void updateProfil(String spesialisasi, String bio, double biayaCoach) {
        this.spesialisasi = spesialisasi;
        this.bio = bio;
        this.biayaCoach = biayaCoach;
    }

    @Override
    public String getRingkasanProfil() {
        return "[Coach] " + getNama() + " | Spesialisasi: " + spesialisasi + " | Tarif: " + biayaCoach;
    }

    public String getSpesialisasi() { return spesialisasi; }
    public String getBio() { return bio; }
    public double getBiayaCoach() { return biayaCoach; }
    public String getKetersediaan() { return ketersediaan; }
}