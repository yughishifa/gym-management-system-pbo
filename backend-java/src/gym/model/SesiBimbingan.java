package gym.model;

import java.time.LocalDate;

public class SesiBimbingan {
    private String sessionId;
    private Member member;
    private PersonalCoach coach;
    private LocalDate tanggalSesi;
    private String catatanBimbingan;

    public SesiBimbingan(
            String sessionId,
            Member member,
            PersonalCoach coach,
            LocalDate tanggalSesi,
            String catatanBimbingan
    ) {
        this.sessionId = sessionId;
        this.member = member;
        this.coach = coach;
        this.tanggalSesi = tanggalSesi;
        this.catatanBimbingan = catatanBimbingan;
    }

    public void tambahCatatan(String catatanBaru) {
        if (this.catatanBimbingan == null || this.catatanBimbingan.isBlank()) {
            this.catatanBimbingan = catatanBaru;
        } else {
            this.catatanBimbingan += " | " + catatanBaru;
        }
    }

    public String getSessionId() { return sessionId; }
    public String getCatatanBimbingan() { return catatanBimbingan; }
}