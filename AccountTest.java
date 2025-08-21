import java.util.Scanner;

public class AccountTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        SavingAcount sa0001 = new SavingAcount();
        sa0001.balance = 10000;
        sa0001.name = "Budi";
        sa0001.displayCustomer();
        sa0001.interestRate = 0.010; // 10% per tahun
        
        //input penarikan dari user
        System.out.println("Masukan jumlah penarikan: ");
        double tarik = input.nextDouble();
        sa0001.withdraw(tarik);

        SavingAcount sa0002 = new SavingAcount();
        sa0002.balance = 20000;
        sa0002.name = "Siti";
        sa0002.displayCustomer(); 
        sa0002.interestRate = 0.015; // 15% per tahun  

        System.out.println("Masukan jumlah penarikan: ");
        tarik = input.nextDouble();
        sa0002.withdraw(tarik);

        input.close();
    }
}
