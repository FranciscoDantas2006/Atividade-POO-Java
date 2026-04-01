// A classe At1 deve ter o mesmo nome do arquivo (At1.java) para que o terminal a reconheça.
public class At1 { 
    // O método main é o ponto de entrada do programa; o Java executa o que estiver aqui dentro.
    public static void main(String[] args) {
        
        // Instancia (cria) dois objetos da classe Employee com valores iniciais.
        Employee e1 = new Employee("Caio", "Figueredo", 5000.0);
        Employee e2 = new Employee("João", "Silva", 3000.0);

        // Exibe o salário anual inicial multiplicando o retorno do método get por 12.
        System.out.println("Salário anual e1: " + (e1.getMonthlySalary() * 12));
        System.out.println("Salário anual e2: " + (e2.getMonthlySalary() * 12));

        // Aplica um aumento de 10%: lê o valor atual, multiplica por 1.1 e salva via método set[cite: 17].
        e1.setMonthlySalary(e1.getMonthlySalary() * 1.10);
        e2.setMonthlySalary(e2.getMonthlySalary() * 1.10);

        // Exibe os salários anuais atualizados após o aumento de 10%[cite: 17].
        System.out.println("\n--- Após aumento de 10% ---");
        System.out.println("Novo anual e1: " + (e1.getMonthlySalary() * 12));
        System.out.println("Novo anual e2: " + (e2.getMonthlySalary() * 12));
    }
}

// Classe Employee que define os atributos do funcionário.
class Employee {
    private String firstName;
    private String lastName;
    private double monthlySalary;

    // Construtor: Inicializa os atributos. Se o salário for negativo, ele não é atribuído[cite: 14, 15].
    public Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        // Validação: o salário só é inicializado se for um valor positivo.
        if (monthlySalary > 0) {
            this.monthlySalary = monthlySalary;
        }
    }

    // Método SET: Altera o salário mensal garantindo que o novo valor seja positivo[cite: 14, 15].
    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary > 0) {
            this.monthlySalary = monthlySalary;
        }
    }

    // Método GET: Retorna o valor atual do salário mensal para uso em cálculos externos[cite: 14].
    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Métodos GET e SET para o primeiro nome[cite: 14].
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    // Métodos GET e SET para o último nome[cite: 14].
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}