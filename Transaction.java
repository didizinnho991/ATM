// Transaction.java
// A superclasse abstrata Transaction representa uma transação no ATM

public abstract class Transaction {
    private int accountNumber;
    private Screen screen;
    private BankDatabase bankDatabase;

    // contrutor de transaction invocado pelas subClasses utilizando super()
    public Transaction(int userAccountNumber, Screen atmScreen, BankDatabase atmBankDatabase) {
        accountNumber = userAccountNumber;
        screen = atmScreen;
        bankDatabase = atmBankDatabase;
    } // fim do construtor da Transaction

    // retorna o número da conta
    public int getAccountNumber() {
        return accountNumber;
    } // fim do método getAccountNumber

    // retorna a referência á tela 
    public Screen getScreen() {
        return screen;
    } // fim do método getScreen

    // retorna a referência ao banco de dados da instituição financeira
    public BankDatabase getBankDatabase() {
        return bankDatabase;
    } // fim do método getBankDatabase

    // realiza a transação (sobrescrita por cada subclasse)
    abstract public void execute();
} // fim da classe Transaction
