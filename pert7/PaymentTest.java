public class PaymentTest {
    public static void main(String[] args) {
        EWalletPayment e1 = new EWalletPayment("ovo", 150000,50000);
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo Awal: " + e1.getBalance());
        e1.processPayment();
        System.out.println("Sisa Saldo: " + e1.getBalance());
        System.out.println(e1.getPaymentDetails());
    }
}
