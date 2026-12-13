package gym.model;

import gym.kontrak.BisaVerifikasi;

public class Admin extends Pengguna implements BisaVerifikasi {
    public Admin(String adminId, String namaAdmin, String email, String password) {
        super(adminId, namaAdmin, email, password, "ADMIN");
    }

    public void kelolaStatusMember(Member member, boolean aktif) {
        member.setStatusAktif(aktif);
    }

    public void kelolaStatusCoach(PersonalCoach coach, String statusKetersediaan) {
        coach.updateKetersediaan(statusKetersediaan);
    }

    public void kelolaPaket(PaketMembership paket, String namaPaket, double harga, int durasiHari) {
        paket.updateDetailPaket(namaPaket, harga, durasiHari);
    }

    @Override
    public void verifikasiPembayaran(Pembayaran pembayaran, String statusBaru) {
        pembayaran.updateStatusBayar(statusBaru);
    }

    @Override
    public String getRingkasanProfil() {
        return "[Admin] " + getNama() + " (" + getEmail() + ")";
    }
}