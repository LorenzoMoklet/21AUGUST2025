public class SavingAcount {
    public double balance;
    public double interestRate = 0.01;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer : " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate);
    }


//Method untuk menarik uang
public void withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Jumlah penarikan tidak boleh negatif.");
    }  if (amount > balance) {
        System.out.println("Saldo tidak cukup untuk penarikan.");
    } else {
        balance -= amount;
        System.out.println("Penarikan berhasil sebesar " + amount);
        System.out.println("Saldo baru " + balance);
    }
}


//method hitung bunga
public void calcInterest() {
    double interest = balance * interestRate/12;
}
}