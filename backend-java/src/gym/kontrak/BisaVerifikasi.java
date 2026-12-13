package gym.kontrak;

import gym.model.Pembayaran;

public interface BisaVerifikasi {
    void verifikasiPembayaran(Pembayaran pembayaran, String statusBaru);
}