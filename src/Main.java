public class Main {
    public static void main(String[] args) {

        EWallet myWallet = new EWallet(1000);

        System.out.println("Başlanğıc balans: " + myWallet.getBalance());


        myWallet.deposit(199);
        System.out.println("Cari balans: " + myWallet.getBalance());



        myWallet.withdraw(399);
        System.out.println("Son balans: " + myWallet.getBalance());
    }
}