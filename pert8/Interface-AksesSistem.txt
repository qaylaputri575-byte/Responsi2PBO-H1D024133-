public interface AksesSistem {

    // method abstrak
    void login(String pin);
    void logout();

    // default method
    default String getRoleAkses() {
        return "Staff Biasa";
    }
}
