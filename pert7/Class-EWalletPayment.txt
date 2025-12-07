public class EWalletPayment implements PaymentMethod {

    private String layanan;
    private double nominalPembayaran;
    private double saldoPengguna;

    public EWalletPayment(String layanan, double saldoPengguna, double nominalPembayaran) {
        this.layanan = layanan;
        this.saldoPengguna = saldoPengguna;
        this.nominalPembayaran = nominalPembayaran;
    }

    @Override
    public String processPayment() {
        double totalBiaya = nominalPembayaran + getTransactionFee();

        if (saldoPengguna >= totalBiaya) {
            saldoPengguna -= totalBiaya;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalui " + layanan;
    }

    @Override
    public double getTransactionFee() {
        return 2000;
    }

    @Override
    public double getBalance() {
        return saldoPengguna;
    }
}
