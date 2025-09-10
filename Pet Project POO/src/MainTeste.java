import java.util.Scanner;

public class MainTeste {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Circle c1 = new Circle();

        System.out.print("Digite o valor do raio do círculo 2: ");
        double circle = sc.nextDouble();
        Circle c2 = new Circle(circle);

        // c1.increase(0.2);
        // c2.increase(1);

        System.out.println("Círculo 1: " + c1.resume());
        System.out.println("Círculo 2: " + c2.resume());

        sc.close();
    }
}