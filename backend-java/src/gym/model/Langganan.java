package gym.model;

import java.time.LocalDate;

public class Langganan {
    private String subscriptionId;
    private Member member;
    private PaketMembership paket;
    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;
    private String statusLangganan;

    public Langganan(
            String subscriptionId,
            Member member,
            PaketMembership paket,
            LocalDate tanggalMulai,
            LocalDate tanggalSelesai,
            String statusLangganan
    ) {
        this.subscriptionId = subscriptionId;
        this.member = member;
        this.paket = paket;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.statusLangganan = statusLangganan;
    }

    public boolean cekStatusAktif() {
        return "AKTIF".equalsIgnoreCase(statusLangganan) && !LocalDate.now().isAfter(tanggalSelesai);
    }

    public void aktifkanLangganan() {
        this.statusLangganan = "AKTIF";
    }

    public String getSubscriptionId() { return subscriptionId; }
    public String getStatusLangganan() { return statusLangganan; }
}