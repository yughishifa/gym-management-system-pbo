package gym.model;

import java.time.LocalDate;

public class Pembayaran {
    private String paymentId;
    private Member member;
    private double jumlahBayar;
    private LocalDate tanggalBayar;
    private String statusBayar;

    public Pembayaran(
            String paymentId,
            Member member,
            double jumlahBayar,
            LocalDate tanggalBayar,
            String statusBayar
    ) {
        this.paymentId = paymentId;
        this.member = member;
        this.jumlahBayar = jumlahBayar;
        this.tanggalBayar = tanggalBayar;
        this.statusBayar = statusBayar;
    }

    public void updateStatusBayar(String statusBaru) {
        this.statusBayar = statusBaru;
    }

    public String getPaymentId() { return paymentId; }
    public double getJumlahBayar() { return jumlahBayar; }
    public String getStatusBayar() { return statusBayar; }
}