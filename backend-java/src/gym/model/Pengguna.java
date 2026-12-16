package gym.model;

public abstract class Pengguna {
    private String id;
    private String nama;
    private String email;
    private String password;
    private String role;

    public Pengguna(String id, String nama, String email, String password, String role) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Method abstrak untuk di-override (Polimorfisme)
    public abstract String getRingkasanProfil();

    public boolean login(String inputEmail, String inputPassword) {
        return this.email.equalsIgnoreCase(inputEmail) && this.password.equals(inputPassword);
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}