import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double raio, area;

        raio = entrada.nextDouble();
        area = 3.14159 * (raio * raio);

        System.out.printf("A=%.4f\n", area);
    }
}
