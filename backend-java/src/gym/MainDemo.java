package gym;

import gym.model.*;
import gym.service.GymService;
import java.time.LocalDate;
import java.util.List;

public class MainDemo {
    public static void main(String[] args) {
        Admin admin = new Admin("ADM-01", "Rina", "admin@gym.id", "admin123");
        Member member = new Member("MBR-01", "Budi", "budi@mail.id", "pass123", "08123456789", true);
        PersonalCoach coach = new PersonalCoach(
                "CCH-01", "Dito", "dito@mail.id", "coach123",
                "Strength & Fat Loss", "Certified Trainer", 150000, "TERSEDIA"
        );

        GymService service = new GymService();
        service.cetakDaftarPengguna(List.of(admin, member, coach));

        // 1. Hitung BMI
        BmiRecord bmi = member.hitungBmi("BMI-01", 68.0, 172.0);
        System.out.println("BMI Budi: " + bmi.getNilaiBmi() + " (" + bmi.getKategori() + ")");

        // 2. Paket, Langganan, Pembayaran & Verifikasi Admin
        PaketMembership paketGold = new PaketMembership("PKG-GOLD", "Gold 30 Hari", 300000, 30);
        Langganan langganan = member.berlangganan("SUB-01", paketGold, LocalDate.now());
        Pembayaran bayar = member.lakukanPembayaran("PAY-01", paketGold.getHarga(), LocalDate.now());
        admin.verifikasiPembayaran(bayar, "LUNAS");
        if ("LUNAS".equalsIgnoreCase(bayar.getStatusBayar())) {
            langganan.aktifkanLangganan();
        }
        System.out.println("Status Bayar: " + bayar.getStatusBayar() + " | Langganan Aktif: " + langganan.cekStatusAktif());

        // 3. Sesi Bimbingan
        SesiBimbingan sesi = member.ikutiBimbingan("SES-01", coach, LocalDate.now(), "Latihan awal");
        coach.bimbingMember(member, sesi, "Fokus form squat");
        System.out.println("Catatan Sesi: " + sesi.getCatatanBimbingan());
    }
}