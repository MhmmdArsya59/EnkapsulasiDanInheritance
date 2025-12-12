package pertemuan7.Inheritance;

public class AccountLatihan2Inheritance {
    String accNo;
    double balance;

    public AccountLatihan2Inheritance(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public void showInfo() {
        System.out.println("Nomor Akun: " + accNo + ", Saldo: " + balance);
    }
}
