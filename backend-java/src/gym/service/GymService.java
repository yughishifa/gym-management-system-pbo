package gym.service;

import gym.model.Pengguna;
import java.util.List;

public class GymService {
    // Polimorfisme: memanggil method abstract getRingkasanProfil() pada berbagai jenis Pengguna
    public void cetakDaftarPengguna(List<Pengguna> daftarPengguna) {
        for (Pengguna p : daftarPengguna) {
            System.out.println(p.getRingkasanProfil());
        }
    }
}