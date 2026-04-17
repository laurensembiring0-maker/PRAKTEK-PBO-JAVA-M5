public class MainGateway {
    public static void main(String[] args) {
        // Membuat Array bertipe Payment (Polymorphism)
        // UPCASTING terjadi di sini (Objek anak masuk ke tipe Bapak)
        Payment[] payments = {
            new EWallet(),    // Upcasting
            new CreditCard()  // Upcasting
        };

        for (Payment p : payments) {
            // Memanggil method process (Polymorphism berjalan)
            p.process(100000);

            // Pengecekan tipe asli dengan instanceof
            if (p instanceof EWallet) {
                // DOWNCASTING: Mengembalikan tipe ke EWallet untuk akses method khusus
                EWallet dompetDigital = (EWallet) p; 
                dompetDigital.inputPin();
            }
            System.out.println("-----------------------------------");
        }
    }
}