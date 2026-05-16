public class BankAccount {
    String nume;
    int varsta;
    double sold;

    public BankAccount(){
        this.nume="???";
        this.varsta = 0;
        this.sold=0;
    }

    public BankAccount(String nume, int varsta, double sold) throws InvalidAmountException {
        this.nume = nume;
        this.varsta = varsta;
        if(sold<0)
            throw new InvalidAmountException("Soldul nu poate sa fie negativ!");
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getVarsta() {
        return varsta;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public double getSold() {
        return sold;
    }

    public void setSold(double sold) {
        this.sold = sold;
    }

    public void createBankAccount(){
        System.out.println("Contul bancar a fost creat cu succes!");
    }

    public void depositMoney(){
        System.out.println("Banii au fost depusi in contul personal!");
    }

    public void withdrawMoney(){
        System.out.println("Banii au fost retrasi in contul personal!");
    }
}
