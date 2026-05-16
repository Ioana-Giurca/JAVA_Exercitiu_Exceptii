public class BankApp {
    public static void main(String[] args) {
        try{
            BankAccount b1 = new BankAccount("Ionel", 67, -85);
            b1.createBankAccount();
            b1.depositMoney();
            b1.withdrawMoney();
        }catch (InvalidAmountException e){
            System.out.println("NU MERGE NUMAR NEGATIVVV!!!!!");}



//        System.out.println("\n\n");
//
//        SavingsAccount s1 = new SavingsAccount("Ionel Sav", 67, 87);
//        s1.depositMoney();
//        s1.withdrawMoney();
    }
}
