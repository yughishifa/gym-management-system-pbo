package gym.model;

import gym.kontrak.BisaHitungBmi;
import java.time.LocalDate;

public class Member extends Pengguna implements BisaHitungBmi {
    private String noHp;
    private boolean statusAktif;

    public Member(String memberId, String nama, String email, String password, String noHp, boolean statusAktif) {
        super(memberId, nama, email, password, "MEMBER");
        this.noHp = noHp;
        this.statusAktif = statusAktif;
    }

    @Override
    public BmiRecord hitungBmi(String bmiId, double beratKg, double tinggiCm) {
        return new BmiRecord(bmiId, beratKg, tinggiCm);
    }

    public Langganan berlangganan(String subscriptionId, PaketMembership paket, LocalDate tanggalMulai) {
        LocalDate tanggalSelesai = tanggalMulai.plusDays(paket.getDurasiHari());
        return new Langganan(subscriptionId, this, paket, tanggalMulai, tanggalSelesai, "MENUNGGU_PEMBAYARAN");
    }

    public Pembayaran lakukanPembayaran(String paymentId, double jumlahBayar, LocalDate tanggalBayar) {
        return new Pembayaran(paymentId, this, jumlahBayar, tanggalBayar, "PENDING");
    }

    public SesiBimbingan ikutiBimbingan(String sessionId, PersonalCoach coach, LocalDate tanggalSesi, String catatan) {
        return new SesiBimbingan(sessionId, this, coach, tanggalSesi, catatan);
    }

    @Override
    public String getRingkasanProfil() {
        return "[Member] " + getNama() + " (" + getEmail() + ") - Aktif: " + statusAktif;
    }

    public String getNoHp() { return noHp; }
    public boolean isStatusAktif() { return statusAktif; }
    public void setStatusAktif(boolean statusAktif) { this.statusAktif = statusAktif; }
}