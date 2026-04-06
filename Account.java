//Accont.java
//Representa uma conta bancária

public class Account {
    private int accountNumber;
    private int pin;
    private double availableBalance;
    private double totalBalance;

    // O construtor Account inicializa os atributos
    public Account(int theAccountNumber, int thePIN, double theAvailableBalance, double theTotalBalance) {
        accountNumber = theAccountNumber;
        pin = thePIN;
        availableBalance = theAvailableBalance;
        totalBalance = theTotalBalance ;
    } // fim do construtor Account

    // determina se um PIN especificado pelo usuário corresponde ao PIN em Accont
    public boolean validatePIN(int userPIN) {
        if (userPIN == pin)
        return true;
        else
        return false;
    } // fim do método validatePIN

    //retorna o saldo disponivel
    public double getAvailableBalance() {
        return availableBalance;
    } // fim de getAvailableBalance
    
    // retorna o saldo disponivel
    public double getTotalBalance() {
        return totalBalance;
    } // fim do metodo getTotalBalance
    
    // acredita uma quantia á conta
    public void credit(double amount) {
        totalBalance += amount; // 
    } // fim do método credit

    // debita uma quantia da conta
    public void debit(double amount) {
        availableBalance -= amount;
        totalBalance -= amount;
    }// fim do metodo debit

    // retorna o número da conta
    public int getAccountNumber() {
        return accountNumber;
    } // fim do metodo getAccountNumber
}    // fim da classe Account
    