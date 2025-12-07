public class EWalletPayment implements PaymentMethod {
    private String eWallet;
    private double jumlahSaldo;
    private double nominalTransaksi;

    // TODO: Buat constructor untuk mengisi nilai atribut
    public EWalletPayment(String eWallet, double jumlahSaldo, double nominalTransaksi) {
        this.eWallet = eWallet;
        this.nominalTransaksi = nominalTransaksi;
        this.jumlahSaldo = jumlahSaldo;
    }

    // TODO: Implementasikan semua method yang ada pada interface PaymentMethod
    @Override
    public void processPayment() {
        System.out.printf("Memproses pembayaran sebesar " +nominalTransaksi);
        double sisaSaldo = jumlahSaldo - (nominalTransaksi + getTransactionFee());
        if(sisaSaldo < 0) {
            System.out.println("\nPembayaran gagal, biaya kurang");
        } else {
            System.out.println("\nPembayaran berhasil");
            this.jumlahSaldo = sisaSaldo;
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalu " + eWallet;
    }

    @Override
    public double getTransactionFee() {
        return 2000;
    }

    @Override
    public double getBalance() {
        return jumlahSaldo;
    }
}
