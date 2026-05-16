public class SavingsAccount extends BankAccount{
    public SavingsAccount() {
    }

    // public SavingsAccount(String nume, int varsta, double sold) {
    //if(sold<0)
    //throw new InvalidAmountException("Soldul nu poate sa fie negativ!");
    // super(nume, varsta, sold);
    //}

    @Override
    public void depositMoney(){
        System.out.println("Banii au fost depusi in contul de economii!");
    }

    @Override
    public void withdrawMoney() {
        System.out.println("Banii au fost extrasi din contul de economii");
    }
}
