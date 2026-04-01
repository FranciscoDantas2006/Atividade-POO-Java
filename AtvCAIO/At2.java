// A classe At2 deve ter o mesmo nome do arquivo (At2.java). É a classe principal.
public class At2 {
    // O método main é a função que inicia o programa e onde testamos a classe Date.
    public static void main(String[] args) {
        // Instancia (cria) um objeto Date passando dia, mês e ano para o construtor. [cite: 22]
        Date d1 = new Date(15, 5, 2026);

        // Chama a função que exibe a data formatada no console. [cite: 21]
        System.out.print("Data cadastrada: ");
        d1.displayDate();

        // Altera o mês usando a função set e exibe novamente para testar a modificação. [cite: 20]
        d1.setMonth(12);
        System.out.print("Data após alteração do mês: ");
        d1.displayDate();
    }
}

// A classe Date define os atributos e comportamentos de uma data. [cite: 18]
class Date {
    // Atributos privados para proteger os dados (encapsulamento). [cite: 18]
    private int day;
    private int month;
    private int year;

    // O Construtor inicializa os atributos se os valores passados forem válidos. [cite: 19]
    public Date(int day, int month, int year) {
        // Validação simples: o dia deve estar entre 1 e 31 e o mês entre 1 e 12. [cite: 19]
        if (day > 0 && day <= 31) this.day = day;
        if (month > 0 && month <= 12) this.month = month;
        this.year = year;
    }

    // Função displayDate: Imprime a data no formato solicitado (DD/MM/YYYY). [cite: 21]
    public void displayDate() {
        // System.out.printf permite formatar a saída; %02d garante dois dígitos (ex: 05 em vez de 5). [cite: 21]
        System.out.printf("%02d/%02d/%d\n", day, month, year);
    }

    // Métodos GET: Funções que permitem ler os valores dos atributos privados. [cite: 20]
    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }

    // Métodos SET: Funções que permitem alterar os valores, garantindo que a nova data seja válida. [cite: 20]
    public void setDay(int day) {
        if (day > 0 && day <= 31) this.day = day;
    }

    public void setMonth(int month) {
        if (month > 0 && month <= 12) this.month = month;
    }

    public void setYear(int year) {
        this.year = year;
    }
}