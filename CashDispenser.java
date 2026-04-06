// CashDispenser.java
// Representa o dispensador de cédulas do ATM

public class CashDispenser {
   
   // O número inicial padrão de cédulas no dispensador
   private final static int INITIAL_COUNT = 500;
   private int count; // Número de cédulas de US$ 20 remanescentes

   // Construtor sem argumentos que inicializa a contagem para o padrão
   public CashDispenser() {
      count = INITIAL_COUNT;
   }

   // Simula a entrega da quantia especificada de cédulas
   public void dispenseCash(int amount) {
      // Calcula o número de cédulas de US$ 20 requerido
      int billsRequired = amount / 20;
      
      // Atualiza a contagem das cédulas subtraindo as entregues
      count -= billsRequired;
   }

   // Indica se o dispensador pode entregar a quantia desejada
   public boolean isSufficientCashAvailable(int amount) {
      // Calcula o número de cédulas de US$ 20 requerido
      int billsRequired = amount / 20;

      // Retorna verdadeiro se houver cédulas suficientes disponíveis
      return count >= billsRequired;
   }
} // Fim da classe CashDispenser