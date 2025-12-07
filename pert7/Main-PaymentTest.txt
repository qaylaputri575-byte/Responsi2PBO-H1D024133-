public class PaymentTest {
    public static void main(String[] args) {

        EWalletPayment bayar = new EWalletPayment("OVO", 100000, 20000);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + bayar.getBalance());

        System.out.println("Memproses pembayaran sebesar 20000...");
        System.out.println(bayar.processPayment());

        System.out.println("Sisa saldo: " + bayar.getBalance());
        System.out.println(bayar.getPaymentDetails());
    }
}
