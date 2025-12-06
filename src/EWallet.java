public class EWallet {
    private double balance;

    public EWallet(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Yatırılan məbləğ müsbət olmalıdır!");
            return;
        }
        balance+= amount;
        System.out.println(amount + " AZN balansınıza əlavə edildi.");

    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Çıxarılacaq məbləğ müsbət olmalıdır!");
            return;
        }

        if (amount > balance) {
            System.out.println("Balansda kifayət qədər məbləğ yoxdur! Mövcud balans: " + balance);
            return;
        }

        balance -= amount;
        System.out.println(amount + " AZN balansdan çıxarıldı.");

    }





}
