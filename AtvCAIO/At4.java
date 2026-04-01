// Classe principal At4 - responsável por rodar o teste da poupança.
public class At4 {
    public static void main(String[] args) {
        // Cria os dois objetos com os saldos iniciais de 2000 e 3000.
        SavingsAccount saver1 = new SavingsAccount(2000.0);
        SavingsAccount saver2 = new SavingsAccount(3000.0);

        // Define a taxa inicial de 4% ao ano.
        SavingsAccount.modifyInterestRate(0.04);

        // Loop que simula a passagem de 12 meses, calculando juros em cada um.
        for (int i = 1; i <= 12; i++) {
            saver1.calculateMonthlyInterest();
            saver2.calculateMonthlyInterest();
        }

        // printf com %.2f: Esta função limita a exibição a 2 casas decimais.
        System.out.printf("Saldo Saver 1 (4%%): %.2f\n", saver1.getBalance());
        System.out.printf("Saldo Saver 2 (4%%): %.2f\n", saver2.getBalance());

        // Altera a taxa para 5% e calcula mais um mês de rendimento.
        SavingsAccount.modifyInterestRate(0.05);
        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        System.out.printf("Novo Saldo Saver 1 (5%%): %.2f\n", saver1.getBalance());
        System.out.printf("Novo Saldo Saver 2 (5%%): %.2f\n", saver2.getBalance());
    }
}

// Classe que contém a lógica da conta poupança.
class SavingsAccount {
    // static: A taxa de juros é a mesma para todas as contas (compartilhada).
    private static double annualInterestRate;
    // Atributo privado: o saldo só pode ser alterado pelas funções da própria classe.
    private double savingsBalance;

    // Construtor: Inicializa o saldo da conta quando o objeto é criado.
    public SavingsAccount(double b) {
        this.savingsBalance = b;
    }

    // Função de cálculo: Aplica a fórmula (Saldo * Taxa / 12) e atualiza o saldo total.
    public void calculateMonthlyInterest() {
        double juroMensal = (savingsBalance * annualInterestRate) / 12;
        this.savingsBalance += juroMensal;
    }

    // Função static: Permite alterar a taxa de juros de todas as contas ao mesmo tempo.
    public static void modifyInterestRate(double novaTaxa) {
        annualInterestRate = novaTaxa;
    }

    // Função Getter: Retorna o saldo atual para ser exibido no terminal.
    public double getBalance() {
        return savingsBalance;
    }
}