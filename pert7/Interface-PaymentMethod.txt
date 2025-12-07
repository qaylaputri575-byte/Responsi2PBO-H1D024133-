public interface PaymentMethod {

    String processPayment();          // memproses pembayaran

    String getPaymentDetails();       // detail transaksi

    double getTransactionFee();       // biaya transaksi

    double getBalance();              // saldo saat ini
}
