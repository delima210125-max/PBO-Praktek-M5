public class MainGateway {
    public static void main(String[] args) {

        // =========================
        // UPCASTING (WAJIB DIKOMENTARI)
        // =========================
        Payment[] payments = {
            new EWallet(),   // UPCASTING: EWallet -> Payment
            new CreditCard() // UPCASTING: CreditCard -> Payment
        };

        for (Payment p : payments) {

            // Polymorphism terjadi di sini
            p.process(100000);

            // =========================
            // DOWNCASTING + TYPE CHECK
            // =========================
            if (p instanceof EWallet) {
                EWallet ew = (EWallet) p; // DOWNCASTING: Payment -> EWallet
                ew.inputPin();
            }
        }
    }
}
