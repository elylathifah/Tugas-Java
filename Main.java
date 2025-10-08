
import com.mycompany.tugaskapsul.AccountBank1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simulasi Sistem Perbankan Digital Bank Tirta Finance ===\n");
        // Buat beberapa akun dengan saldo awal
        AccountBank1 akunEly = new AccountBank1("123", "Ely", 2000000.0);  // membuat objek akun ely dengan nomor rekening"1234" dan nama pemilik "Ely" dg jumlah saldo 2000000
        AccountBank1 akunMila = new AccountBank1("456", "Mila", 1500000.0);  // Saldo awal Rp1.500.000
        
        System.out.println(); //mencetak baris kosong untuk pemisah
        
        // Skenario 1: Deposit valid dan invalid
        System.out.println("--- Skenario Deposit ---");
        akunEly.deposit(500000.0);  // Valid
        akunEly.deposit(-100000.0); // Invalid
        akunEly.printBalance(); //menampilkan saldo akun ely setelah operasi deposit
        System.out.println();
        
        // Skenario 2: Withdraw dengan PIN 
        System.out.println("--- Skenario Penarikan ---");
        akunEly.withdraw("1234", 300000.0);   // Valid (PIN benar)
        akunEly.withdraw("1234", -100.0);
        akunEly.withdraw("1234", 12000000.0); // Invalid 
        akunEly.printBalance(); //menampilkan saldo akun setelah penarikan 
        System.out.println();
        
        //Skenario 3: Transfer
        System.out.println("--- Skenario Transfer ---");
        // Transfer valid: Hanya print "Transfer berhasil..." 
        akunEly.transfer("1234", akunMila, 500000.0);  
        // Transfer invalid
        akunEly.transfer("1234", akunMila, 5000000.0);
        // Tampilkan saldo akhir saja (untuk kedua akun)
        akunEly.printBalance();
        akunMila.printBalance();
        System.out.println();
        

        // Skenario 4: Tampilkan riwayat transaksi
        System.out.println("--- Riwayat Transaksi ---");
        akunEly.printTransactionHistory();
        akunEly.printBalance();
        akunMila.printTransactionHistory();
        akunMila.printBalance();
        System.out.println("=== Simulasi Selesai ==="); 

    }
}