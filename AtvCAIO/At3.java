// A classe At3 é a classe principal. Ela deve ter o mesmo nome do arquivo At3.java.
public class At3 {
    // O método main é a função onde o programa começa. Ele cria os objetos e executa os cálculos.
    public static void main(String[] args) {
        // Criação de pontos para formar um quadrado.
        Point p1 = new Point(0, 0);
        Point p2 = new Point(5, 0);
        Point p3 = new Point(5, 5);
        Point p4 = new Point(0, 5);

        // Instancia um objeto Square (Quadrado) usando os pontos criados.
        Square sq = new Square(p1, p2, p3, p4);

        // Exibe o cálculo da área chamando a função getArea do objeto sq.
        System.out.println("Área do Quadrado: " + sq.getArea());
    }
}

// A classe Point representa uma coordenada no plano, essencial para definir os vértices das formas.
class Point {
    double x, y;
    // O construtor de Point inicializa as coordenadas x e y do ponto.
    public Point(double x, double y) { 
        this.x = x; 
        this.y = y; 
    }
}

// A superclasse Quadrilateral serve de base para todas as formas de quatro lados.
class Quadrilateral {
    // Atributos protected permitem que as classes filhas acessem os pontos diretamente.
    protected Point p1, p2, p3, p4;

    // O construtor de Quadrilateral recebe e armazena os quatro vértices da forma.
    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1; 
        this.p2 = p2; 
        this.p3 = p3; 
        this.p4 = p4;
    }
}

// A classe Square herda de Quadrilateral, aproveitando sua estrutura de pontos.
class Square extends Quadrilateral {
    // O construtor de Square usa o 'super' para enviar os pontos para o construtor da classe pai.
    public Square(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    // A função getArea calcula a área do quadrado (lado * lado).
    public double getArea() {
        // Calcula o comprimento do lado subtraindo as coordenadas x de dois pontos horizontais.
        // Math.abs garante que o resultado seja positivo.
        double side = Math.abs(p1.x - p2.x); 
        return side * side;
    }
}