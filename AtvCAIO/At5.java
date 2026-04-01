// A classe At5 é a classe principal. O nome do arquivo deve ser At5.java.
public class At5 {
    // O método main é a função onde o Java inicia a execução e testa as classes.
    public static void main(String[] args) {
        
        // Criamos um array de 'Employee'. Isso é Polimorfismo: uma lista genérica
        // que pode guardar qualquer tipo de funcionário (Horista, Assalariado, etc).
        Employee[] lista = new Employee[2];

        // Colocamos um funcionário que ganha por hora na primeira posição.
        // Dados: Nome, Sobrenome, CPF, Valor da Hora (20.0), Horas Trabalhadas (45.0).
        lista[0] = new HourlyEmployee("Caio", "Figueredo", "123.456", 20.0, 45.0);

        // Colocamos um funcionário de salário fixo na segunda posição.
        // (Nota: Esta classe SalariedEmployee deve estar definida abaixo para funcionar).
        lista[1] = new SalariedEmployee("Joao", "Silva", "987.654", 1200.0);

        // O loop 'for' percorre a lista e trata todos apenas como 'Employee'.
        for (Employee e : lista) {
            // A função toString() busca os dados do texto formatado.
            System.out.println(e.toString());
            // A função earnings() calcula o salário de acordo com o tipo real do objeto.
            System.out.println("Ganho total: R$ " + e.earnings());
            System.out.println("---------------------------------------");
        }
    }
}

// Classe abstrata: serve de molde e não permite criar um objeto "Employee" direto.
abstract class Employee {
    private String firstName, lastName, cpf;

    // O Construtor recebe os dados básicos e os armazena nos atributos privados.
    public Employee(String f, String l, String c) {
        this.firstName = f; 
        this.lastName = l; 
        this.cpf = c;
    }

    // Método abstrato: define que todo funcionário TEM que ter um cálculo de ganho,
    // mas a regra do cálculo fica para as classes filhas decidirem.
    public abstract double earnings();

    // Função que transforma os dados do objeto em uma linha de texto organizada.
    @Override
    public String toString() {
        return String.format("Nome: %s %s | CPF: %s", firstName, lastName, cpf);
    }
}

// Subclasse para funcionários que ganham por hora.
class HourlyEmployee extends Employee {
    private double wage;  // preço da hora
    private double hours; // horas trabalhadas

    // O construtor usa o 'super' para enviar o nome e CPF para a classe pai.
    public HourlyEmployee(String f, String l, String c, double w, double h) {
        super(f, l, c);
        this.wage = w; 
        this.hours = h;
    }

    // Função que calcula o salário: horas normais até 40h, e 1.5x para o que passar disso.
    @Override
    public double earnings() {
        if (hours <= 40) {
            return wage * hours;
        } else {
            // Cálculo: (40h normais) + (horas extras com bônus de 50%).
            return (40 * wage) + ((hours - 40) * wage * 1.5);
        }
    }
}

// Subclasse para funcionários com salário fixo semanal.
class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String f, String l, String c, double s) {
        super(f, l, c);
        this.weeklySalary = s;
    }

    // Função de ganho: apenas retorna o valor fixo definido no contrato.
    @Override
    public double earnings() {
        return weeklySalary;
    }
}